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
public abstract class mcb extends ch9 implements rle {
    public static final kcb I3 = new v81();
    public static final lcb J3 = new v81();
    public ValueAnimator A3;
    public boolean B3;
    public final sn C3;
    public final sn D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public jcb[] j3;
    public final ecb k3;
    public final sn l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public ubf s3;
    public ubf t3;
    public boolean u3;
    public boolean v3;
    public vv8 w3;
    public int x3;
    public ubf y3;
    public float z3;

    public mcb(int i, ule uleVar, Context context) {
        super(context, uleVar);
        this.i3 = 6.5f;
        this.j3 = null;
        i63 i63Var = i63.h;
        this.l3 = new sn(360L, this, i63Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new sn(350L, this, i63Var);
        this.D3 = new sn(350L, this, i63Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, nm.M(2.0f), 0);
        ecb ecbVar = new ecb(this);
        this.k3 = ecbVar;
        setAdapter(ecbVar);
        xb6 xb6Var = new xb6();
        setLayoutManager(xb6Var);
        xb6Var.i1(0);
        setSelectorRadius(nm.M(15.0f));
        setSelectorType(1);
        int i2 = yle.c6;
        ane.l(this, 20, i2, uleVar);
        paint.setColor(yle.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new c99(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(t9f.w0, Integer.valueOf(i), new w24(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(mcb mcbVar, float f) {
        mcbVar.setCategoriesShownT(f);
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - nm.M(1.0f);
        if (view instanceof icb) {
            icb icbVar = (icb) view;
            f = sh4.z(1.0f, icbVar.I, 0.15f, 0.85f) * icbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof icb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof icb) {
                float s = nm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((icb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return tuh.e(8200);
    }

    public final void L1(ied iedVar, long j) {
        jcb[] jcbVarArr;
        this.j3 = new jcb[iedVar.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = iedVar.groups.size();
            jcbVarArr = this.j3;
            if (i >= size) {
                break;
            }
            r1c r1cVar = iedVar.groups.get(i);
            ?? obj = new Object();
            obj.c = r1cVar.icon_emoji_id;
            if (r1cVar instanceof u1c) {
                obj.a = "premium";
            } else {
                obj.a = TextUtils.concat((CharSequence[]) r1cVar.emoticons.toArray(new String[0])).toString();
            }
            obj.b = r1cVar instanceof t1c;
            obj.d = r1cVar.title;
            jcbVarArr[i] = obj;
            i++;
        }
        this.j3 = N1(jcbVarArr);
        this.k3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.B3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        S1(z2, z);
    }

    public final void M1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void O1() {
        int M = (nm.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new qwa((o04) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, i63.h);
    }

    public void Q1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof icb) {
                int U = RecyclerView.U(childAt);
                icb icbVar = (icb) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                icbVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void R1(jcb jcbVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                jcb[] jcbVarArr = this.j3;
                if (i >= jcbVarArr.length) {
                    break;
                } else if (jcbVarArr[i] == jcbVar) {
                    break;
                } else {
                    i++;
                }
            }
            Q1(i);
        }
        i = -1;
        Q1(i);
    }

    public final void S1(boolean z, boolean z2) {
        int length;
        this.B3 = z;
        ?? r5 = z;
        if (this.j3 == null) {
            r5 = 0;
        }
        if (this.z3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.z3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.A3 = ofFloat;
            ofFloat.addUpdateListener(new f8a(this, (byte) 24));
            this.A3.addListener(new eza(this, (byte) 4));
            this.A3.setInterpolator(i63.h);
            ValueAnimator valueAnimator2 = this.A3;
            jcb[] jcbVarArr = this.j3;
            if (jcbVarArr == null) {
                length = 5;
            } else {
                length = jcbVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.A3.start();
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
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof icb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mcb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public jcb getSelectedCategory() {
        int i;
        jcb[] jcbVarArr = this.j3;
        if (jcbVarArr != null && (i = this.x3) >= 0 && i < jcbVarArr.length) {
            return jcbVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        S1(this.B3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vv8 vv8Var = this.w3;
        if (vv8Var != null) {
            vv8Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        ubf ubfVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof icb) {
                z = true;
            } else {
                if (childAt.getRight() > this.r3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.u3;
        if (z3 != z2) {
            this.u3 = z2;
            ubf ubfVar2 = this.s3;
            if (ubfVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                ubfVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (ubfVar = this.s3) != null) {
            ubfVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            ubf ubfVar3 = this.t3;
            if (ubfVar3 != null) {
                ubfVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.o3;
        if (paint == null) {
            paint = new Paint(1);
            this.o3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231236).mutate();
        this.m3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231235).mutate();
        this.n3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.r3 = i;
    }

    public void setOnCategoryClick(ubf ubfVar) {
        this.y3 = ubfVar;
    }

    public void setOnScrollFully(ubf ubfVar) {
        this.t3 = ubfVar;
    }

    public void setOnScrollIntoOccupiedWidth(ubf ubfVar) {
        this.s3 = ubfVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(yle.u0(yle.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public jcb[] N1(jcb[] jcbVarArr) {
        return jcbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
