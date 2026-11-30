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
public abstract class o6b extends ra9 implements qrb {
    public static final m6b F3 = new c71();
    public static final n6b G3 = new c71();
    public final mm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public l6b[] g3;
    public final g6b h3;
    public final mm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public ngc p3;
    public ngc q3;
    public boolean r3;
    public boolean s3;
    public eu8 t3;
    public int u3;
    public ngc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final mm z3;

    public o6b(int i, trb trbVar, Context context) {
        super(context, trbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        v43 v43Var = v43.h;
        this.i3 = new mm(360L, this, v43Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new mm(350L, this, v43Var);
        this.A3 = new mm(350L, this, v43Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, hl.M(2.0f), 0);
        g6b g6bVar = new g6b(this);
        this.h3 = g6bVar;
        setAdapter(g6bVar);
        e76 e76Var = new e76();
        setLayoutManager(e76Var);
        e76Var.i1(0);
        setSelectorRadius(hl.M(15.0f));
        setSelectorType(1);
        int i2 = xrb.i6;
        vsb.l(this, 20, i2, trbVar);
        paint.setColor(xrb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new h79(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(wec.t0, Integer.valueOf(i), new oz3(this, currentTimeMillis, (byte) 1));
    }

    public static void C1(o6b o6bVar, float f) {
        o6bVar.setCategoriesShownT(f);
    }

    public static void D1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - hl.M(1.0f);
        if (view instanceof k6b) {
            k6b k6bVar = (k6b) view;
            f = se4.A(1.0f, k6bVar.F, 0.15f, 0.85f) * k6bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof k6b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof k6b) {
                float s = hl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((k6b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean E1() {
        return oa6.e(8200);
    }

    public final void F1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        l6b[] l6bVarArr;
        this.g3 = new l6b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            l6bVarArr = this.g3;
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
            l6bVarArr[i] = obj;
            i++;
        }
        this.g3 = H1(l6bVarArr);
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
        int M = (hl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new lqa((dx3) this, M));
    }

    public final void J1() {
        z0(-getScrollToStartWidth(), 0, v43.h);
    }

    public void K1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof k6b) {
                int S = RecyclerView.S(childAt);
                k6b k6bVar = (k6b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                k6bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void L1(l6b l6bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                l6b[] l6bVarArr = this.g3;
                if (i >= l6bVarArr.length) {
                    break;
                } else if (l6bVarArr[i] == l6bVar) {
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
            ofFloat.addUpdateListener(new opa(this, (byte) 10));
            this.x3.addListener(new gs9(this, (byte) 21));
            this.x3.setInterpolator(v43.h);
            ValueAnimator valueAnimator2 = this.x3;
            l6b[] l6bVarArr = this.g3;
            if (l6bVarArr == null) {
                length = 5;
            } else {
                length = l6bVarArr.length;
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
            if (!(F instanceof k6b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public l6b getSelectedCategory() {
        int i;
        l6b[] l6bVarArr = this.g3;
        if (l6bVarArr != null && (i = this.u3) >= 0 && i < l6bVarArr.length) {
            return l6bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        ngc ngcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof k6b) {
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
            ngc ngcVar2 = this.p3;
            if (ngcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                ngcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (ngcVar = this.p3) != null) {
            ngcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            ngc ngcVar3 = this.q3;
            if (ngcVar3 != null) {
                ngcVar3.a(Boolean.valueOf(z));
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
        eu8 eu8Var = this.t3;
        if (eu8Var != null) {
            eu8Var.requestLayout();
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

    public void setOnCategoryClick(ngc ngcVar) {
        this.v3 = ngcVar;
    }

    public void setOnScrollFully(ngc ngcVar) {
        this.q3 = ngcVar;
    }

    public void setOnScrollIntoOccupiedWidth(ngc ngcVar) {
        this.p3 = ngcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(xrb.v0(xrb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public l6b[] H1(l6b[] l6bVarArr) {
        return l6bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
