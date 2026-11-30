package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class i5b extends l99 implements hqb {
    public static final g5b F3 = new c71();
    public static final h5b G3 = new c71();
    public final lm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public f5b[] g3;
    public final a5b h3;
    public final lm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public gfc p3;
    public gfc q3;
    public boolean r3;
    public boolean s3;
    public vs8 t3;
    public int u3;
    public gfc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final lm z3;

    public i5b(int i, kqb kqbVar, Context context) {
        super(context, kqbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        t43 t43Var = t43.h;
        this.i3 = new lm(360L, this, t43Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new lm(350L, this, t43Var);
        this.A3 = new lm(350L, this, t43Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, gl.M(2.0f), 0);
        a5b a5bVar = new a5b(this);
        this.h3 = a5bVar;
        setAdapter(a5bVar);
        a66 a66Var = new a66();
        setLayoutManager(a66Var);
        a66Var.i1(0);
        setSelectorRadius(gl.M(15.0f));
        setSelectorType(1);
        int i2 = pqb.i6;
        nrb.l(this, 20, i2, kqbVar);
        paint.setColor(pqb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new b69(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(pdc.t0, Integer.valueOf(i), new lz3(this, currentTimeMillis, (byte) 1));
    }

    public static void C1(i5b i5bVar, float f) {
        i5bVar.setCategoriesShownT(f);
    }

    public static void D1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - gl.M(1.0f);
        if (view instanceof e5b) {
            e5b e5bVar = (e5b) view;
            f = me4.A(1.0f, e5bVar.F, 0.15f, 0.85f) * e5bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof e5b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof e5b) {
                float s = gl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((e5b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean E1() {
        return l96.e(8200);
    }

    public final void F1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        f5b[] f5bVarArr;
        this.g3 = new f5b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            f5bVarArr = this.g3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            ?? obj = new Object();
            obj.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                obj.a = "premium";
            } else {
                obj.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            obj.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            obj.d = emojiGroup.title;
            f5bVarArr[i] = obj;
            i++;
        }
        this.g3 = H1(f5bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        M1(z2, z);
    }

    public final void G1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void I1() {
        int M = (gl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new epa((ax3) this, M));
    }

    public final void J1() {
        z0(-getScrollToStartWidth(), 0, t43.h);
    }

    public void K1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof e5b) {
                int S = RecyclerView.S(childAt);
                e5b e5bVar = (e5b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                e5bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void L1(f5b f5bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                f5b[] f5bVarArr = this.g3;
                if (i >= f5bVarArr.length) {
                    break;
                } else if (f5bVarArr[i] == f5bVar) {
                    break;
                } else {
                    i++;
                }
            }
            K1(i);
        }
        i = -1;
        K1(i);
    }

    public final void M1(boolean z, boolean z2) {
        int length;
        this.y3 = z;
        ?? r5 = z;
        if (this.g3 == null) {
            r5 = 0;
        }
        if (this.w3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.w3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x3 = ofFloat;
            ofFloat.addUpdateListener(new hoa(this, (byte) 10));
            this.x3.addListener(new zq9(this, (byte) 21));
            this.x3.setInterpolator(t43.h);
            ValueAnimator valueAnimator2 = this.x3;
            f5b[] f5bVarArr = this.g3;
            if (f5bVarArr == null) {
                length = 5;
            } else {
                length = f5bVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.x3.start();
            return;
        }
        if (r5 != 0) {
            f = 1.0f;
        }
        setCategoriesShownT(f);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (!(F instanceof e5b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public f5b getSelectedCategory() {
        int i;
        f5b[] f5bVarArr = this.g3;
        if (f5bVarArr != null && (i = this.u3) >= 0 && i < f5bVarArr.length) {
            return f5bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        gfc gfcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof e5b) {
                z = true;
            } else {
                if (childAt.getRight() > this.o3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.r3;
        if (z3 != z2) {
            this.r3 = z2;
            gfc gfcVar2 = this.p3;
            if (gfcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                gfcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (gfcVar = this.p3) != null) {
            gfcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            gfc gfcVar3 = this.q3;
            if (gfcVar3 != null) {
                gfcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vs8 vs8Var = this.t3;
        if (vs8Var != null) {
            vs8Var.requestLayout();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.l3;
        if (paint == null) {
            paint = new Paint(1);
            this.l3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231233).mutate();
        this.j3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231232).mutate();
        this.k3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.o3 = i;
    }

    public void setOnCategoryClick(gfc gfcVar) {
        this.v3 = gfcVar;
    }

    public void setOnScrollFully(gfc gfcVar) {
        this.q3 = gfcVar;
    }

    public void setOnScrollIntoOccupiedWidth(gfc gfcVar) {
        this.p3 = gfcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(pqb.v0(pqb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public f5b[] H1(f5b[] f5bVarArr) {
        return f5bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
