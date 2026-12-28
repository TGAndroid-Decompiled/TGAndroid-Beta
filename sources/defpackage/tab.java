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
public abstract class tab extends kf9 implements tie {
    public static final rab I3 = new u81();
    public static final sab J3 = new u81();
    public ValueAnimator A3;
    public boolean B3;
    public final sn C3;
    public final sn D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public qab[] j3;
    public final lab k3;
    public final sn l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public d8f s3;
    public d8f t3;
    public boolean u3;
    public boolean v3;
    public cu8 w3;
    public int x3;
    public d8f y3;
    public float z3;

    public tab(int i, wie wieVar, Context context) {
        super(context, wieVar);
        this.i3 = 6.5f;
        this.j3 = null;
        h63 h63Var = h63.h;
        this.l3 = new sn(360L, this, h63Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new sn(350L, this, h63Var);
        this.D3 = new sn(350L, this, h63Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, nm.M(2.0f), 0);
        lab labVar = new lab(this);
        this.k3 = labVar;
        setAdapter(labVar);
        tb6 tb6Var = new tb6();
        setLayoutManager(tb6Var);
        tb6Var.i1(0);
        setSelectorRadius(nm.M(15.0f));
        setSelectorType(1);
        int i2 = aje.c6;
        cke.l(this, 20, i2, wieVar);
        paint.setColor(aje.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new i79(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(b6f.w0, Integer.valueOf(i), new v24(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(tab tabVar, float f) {
        tabVar.setCategoriesShownT(f);
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - nm.M(1.0f);
        if (view instanceof pab) {
            pab pabVar = (pab) view;
            f = rh4.z(1.0f, pabVar.I, 0.15f, 0.85f) * pabVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof pab) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof pab) {
                float s = nm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((pab) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return crh.e(8200);
    }

    public final void L1(obd obdVar, long j) {
        qab[] qabVarArr;
        this.j3 = new qab[obdVar.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = obdVar.groups.size();
            qabVarArr = this.j3;
            if (i >= size) {
                break;
            }
            azb azbVar = obdVar.groups.get(i);
            ?? obj = new Object();
            obj.c = azbVar.icon_emoji_id;
            if (azbVar instanceof dzb) {
                obj.a = "premium";
            } else {
                obj.a = TextUtils.concat((CharSequence[]) azbVar.emoticons.toArray(new String[0])).toString();
            }
            obj.b = azbVar instanceof czb;
            obj.d = azbVar.title;
            qabVarArr[i] = obj;
            i++;
        }
        this.j3 = N1(qabVarArr);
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
        post(new zya((n04) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, h63.h);
    }

    public void Q1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof pab) {
                int U = RecyclerView.U(childAt);
                pab pabVar = (pab) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                pabVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void R1(qab qabVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                qab[] qabVarArr = this.j3;
                if (i >= qabVarArr.length) {
                    break;
                } else if (qabVarArr[i] == qabVar) {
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
            ofFloat.addUpdateListener(new k6a(this, (byte) 24));
            this.A3.addListener(new jxa(this, (byte) 4));
            this.A3.setInterpolator(h63.h);
            ValueAnimator valueAnimator2 = this.A3;
            qab[] qabVarArr = this.j3;
            if (qabVarArr == null) {
                length = 5;
            } else {
                length = qabVarArr.length;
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
            if (!(H instanceof pab) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tab.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public qab getSelectedCategory() {
        int i;
        qab[] qabVarArr = this.j3;
        if (qabVarArr != null && (i = this.x3) >= 0 && i < qabVarArr.length) {
            return qabVarArr[i];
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
        cu8 cu8Var = this.w3;
        if (cu8Var != null) {
            cu8Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        d8f d8fVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof pab) {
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
            d8f d8fVar2 = this.s3;
            if (d8fVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                d8fVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (d8fVar = this.s3) != null) {
            d8fVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            d8f d8fVar3 = this.t3;
            if (d8fVar3 != null) {
                d8fVar3.a(Boolean.valueOf(z));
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

    public void setOnCategoryClick(d8f d8fVar) {
        this.y3 = d8fVar;
    }

    public void setOnScrollFully(d8f d8fVar) {
        this.t3 = d8fVar;
    }

    public void setOnScrollIntoOccupiedWidth(d8f d8fVar) {
        this.s3 = d8fVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(aje.u0(aje.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public qab[] N1(qab[] qabVarArr) {
        return qabVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
