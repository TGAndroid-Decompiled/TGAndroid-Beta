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
public abstract class l5b extends rb9 implements tue {
    public static final k5b I3 = new k5b((byte) 0);
    public static final k5b J3 = new k5b((byte) 1);
    public ValueAnimator A3;
    public boolean B3;
    public final un C3;
    public final un D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public j5b[] j3;
    public final e5b k3;
    public final un l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public yjf s3;
    public yjf t3;
    public boolean u3;
    public boolean v3;
    public ti8 w3;
    public int x3;
    public yjf y3;
    public float z3;

    public l5b(int i, wue wueVar, Context context) {
        super(context, wueVar);
        this.i3 = 6.5f;
        this.j3 = null;
        t43 t43Var = t43.h;
        this.l3 = new un(360L, this, t43Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new un(350L, this, t43Var);
        this.D3 = new un(350L, this, t43Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, pm.M(2.0f), 0);
        e5b e5bVar = new e5b(this);
        this.k3 = e5bVar;
        setAdapter(e5bVar);
        l86 l86Var = new l86();
        setLayoutManager(l86Var);
        l86Var.i1(0);
        setSelectorRadius(pm.M(15.0f));
        setSelectorType(1);
        int i2 = ave.c6;
        bwe.l(this, 20, i2, wueVar);
        paint.setColor(ave.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new t39(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(zhf.w0, Integer.valueOf(i), new c14(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(l5b l5bVar, float f) {
        l5bVar.setCategoriesShownT(f);
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - pm.M(1.0f);
        if (view instanceof i5b) {
            i5b i5bVar = (i5b) view;
            f = of4.A(1.0f, i5bVar.I, 0.15f, 0.85f) * i5bVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof i5b) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i5b) {
                float s = pm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((i5b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return a3i.e(8200);
    }

    public final void L1(pmd pmdVar, long j) {
        j5b[] j5bVarArr;
        this.j3 = new j5b[pmdVar.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = pmdVar.groups.size();
            j5bVarArr = this.j3;
            if (i >= size) {
                break;
            }
            gwb gwbVar = pmdVar.groups.get(i);
            ?? obj = new Object();
            obj.c = gwbVar.icon_emoji_id;
            if (gwbVar instanceof jwb) {
                obj.a = "premium";
            } else {
                obj.a = TextUtils.concat((CharSequence[]) gwbVar.emoticons.toArray(new String[0])).toString();
            }
            obj.b = gwbVar instanceof iwb;
            obj.d = gwbVar.title;
            j5bVarArr[i] = obj;
            i++;
        }
        this.j3 = N1(j5bVarArr);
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
        int M = (pm.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new jva((xy3) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, t43.h);
    }

    public void Q1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof i5b) {
                int U = RecyclerView.U(childAt);
                i5b i5bVar = (i5b) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                i5bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void R1(j5b j5bVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                j5b[] j5bVarArr = this.j3;
                if (i >= j5bVarArr.length) {
                    break;
                } else if (j5bVarArr[i] == j5bVar) {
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
            ofFloat.addUpdateListener(new f2a(this, (byte) 24));
            this.A3.addListener(new msa(this, (byte) 4));
            this.A3.setInterpolator(t43.h);
            ValueAnimator valueAnimator2 = this.A3;
            j5b[] j5bVarArr = this.j3;
            if (j5bVarArr == null) {
                length = 5;
            } else {
                length = j5bVarArr.length;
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
            if (!(H instanceof i5b) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l5b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public j5b getSelectedCategory() {
        int i;
        j5b[] j5bVarArr = this.j3;
        if (j5bVarArr != null && (i = this.x3) >= 0 && i < j5bVarArr.length) {
            return j5bVarArr[i];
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
        ti8 ti8Var = this.w3;
        if (ti8Var != null) {
            ti8Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        yjf yjfVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof i5b) {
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
            yjf yjfVar2 = this.s3;
            if (yjfVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                yjfVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (yjfVar = this.s3) != null) {
            yjfVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            yjf yjfVar3 = this.t3;
            if (yjfVar3 != null) {
                yjfVar3.a(Boolean.valueOf(z));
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

    public void setOnCategoryClick(yjf yjfVar) {
        this.y3 = yjfVar;
    }

    public void setOnScrollFully(yjf yjfVar) {
        this.t3 = yjfVar;
    }

    public void setOnScrollIntoOccupiedWidth(yjf yjfVar) {
        this.s3 = yjfVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(ave.u0(ave.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public j5b[] N1(j5b[] j5bVarArr) {
        return j5bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
