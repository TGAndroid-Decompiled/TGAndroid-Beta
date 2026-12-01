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
public abstract class t7b extends tb9 implements vsb {
    public static final r7b F3 = new n71();
    public static final s7b G3 = new n71();
    public final lm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public q7b[] g3;
    public final l7b h3;
    public final lm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public shc p3;
    public shc q3;
    public boolean r3;
    public boolean s3;
    public hv8 t3;
    public int u3;
    public shc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final lm z3;

    public t7b(int i, ysb ysbVar, Context context) {
        super(context, ysbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        q53 q53Var = q53.h;
        this.i3 = new lm(360L, this, q53Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new lm(350L, this, q53Var);
        this.A3 = new lm(350L, this, q53Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, gl.M(2.0f), 0);
        l7b l7bVar = new l7b(this);
        this.h3 = l7bVar;
        setAdapter(l7bVar);
        b86 b86Var = new b86();
        setLayoutManager(b86Var);
        b86Var.i1(0);
        setSelectorRadius(gl.M(15.0f));
        setSelectorType(1);
        int i2 = ctb.i6;
        aub.l(this, 20, i2, ysbVar);
        paint.setColor(ctb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new k89(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(bgc.t0, Integer.valueOf(i), new l04(this, currentTimeMillis, (byte) 1));
    }

    public static void F1(t7b t7bVar, float f) {
        t7bVar.setCategoriesShownT(f);
    }

    public static void G1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - gl.M(1.0f);
        if (view instanceof p7b) {
            p7b p7bVar = (p7b) view;
            f = of4.A(1.0f, p7bVar.F, 0.15f, 0.85f) * p7bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof p7b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof p7b) {
                float s = gl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((p7b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean H1() {
        return mb6.e(8200);
    }

    public final void I1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        q7b[] q7bVarArr;
        this.g3 = new q7b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            q7bVarArr = this.g3;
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
            q7bVarArr[i] = obj;
            i++;
        }
        this.g3 = K1(q7bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        P1(z2, z);
    }

    public final void J1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void L1() {
        int M = (gl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new hoa((by3) this, M));
    }

    public final void M1() {
        A0(-getScrollToStartWidth(), 0, q53.h);
    }

    public void N1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof p7b) {
                int S = RecyclerView.S(childAt);
                p7b p7bVar = (p7b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                p7bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void O1(q7b q7bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                q7b[] q7bVarArr = this.g3;
                if (i >= q7bVarArr.length) {
                    break;
                } else if (q7bVarArr[i] == q7bVar) {
                    break;
                } else {
                    i++;
                }
            }
            N1(i);
        }
        i = -1;
        N1(i);
    }

    public final void P1(boolean z, boolean z2) {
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
            ofFloat.addUpdateListener(new mia(this, (byte) 14));
            this.x3.addListener(new ya9(this, (byte) 23));
            this.x3.setInterpolator(q53.h);
            ValueAnimator valueAnimator2 = this.x3;
            q7b[] q7bVarArr = this.g3;
            if (q7bVarArr == null) {
                length = 5;
            } else {
                length = q7bVarArr.length;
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
            if (!(F instanceof p7b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public q7b getSelectedCategory() {
        int i;
        q7b[] q7bVarArr = this.g3;
        if (q7bVarArr != null && (i = this.u3) >= 0 && i < q7bVarArr.length) {
            return q7bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        shc shcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof p7b) {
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
            shc shcVar2 = this.p3;
            if (shcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                shcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (shcVar = this.p3) != null) {
            shcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            shc shcVar3 = this.q3;
            if (shcVar3 != null) {
                shcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        P1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        hv8 hv8Var = this.t3;
        if (hv8Var != null) {
            hv8Var.requestLayout();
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

    public void setOnCategoryClick(shc shcVar) {
        this.v3 = shcVar;
    }

    public void setOnScrollFully(shc shcVar) {
        this.q3 = shcVar;
    }

    public void setOnScrollIntoOccupiedWidth(shc shcVar) {
        this.p3 = shcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(ctb.v0(ctb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public q7b[] K1(q7b[] q7bVarArr) {
        return q7bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
