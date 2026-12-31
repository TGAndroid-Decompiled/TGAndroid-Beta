package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class trf extends FrameLayout implements tue {
    public static final int x0 = 0;
    public srf H;
    public final int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public final GradientDrawable S;
    public int T;
    public int U;
    public int V;
    public int W;
    public float a;
    public int a0;
    public sjf b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final t43 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final o6a m0;
    public boolean n;
    public final wue n0;
    public ValueAnimator o0;
    public sjf p0;
    public boolean q0;
    public int r;
    public cy5 r0;
    public boolean s;
    public prf s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final u98 w;
    public cn0 w0;
    public final wf2 x;
    public final qma y;

    public trf(int i, wue wueVar, Context context, boolean z) {
        super(context);
        float f;
        int i2;
        int i3;
        int i4;
        this.a = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.h = new ArrayList();
        this.r = 16;
        this.K = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.T = ave.pi;
        this.U = ave.oi;
        this.V = ave.ni;
        this.W = ave.qi;
        this.a0 = ave.m8;
        this.e0 = t43.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new o6a(this, (byte) 20);
        this.u0 = new Paint(1);
        this.n0 = wueVar;
        this.I = i;
        dd8.n(textPaint2, pm.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        dd8.n(textPaint, pm.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(pm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(ave.u0(this.T, wueVar));
        if (i == -2) {
            float O = pm.O(13.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        } else {
            float O2 = pm.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        u98 u98Var = new u98((byte) 12, context, this);
        this.w = u98Var;
        u98Var.setOverScrollMode(2);
        if (z) {
            u98Var.setItemAnimator(null);
        } else {
            ((ad3) u98Var.getItemAnimator()).C = false;
        }
        if (i == -2) {
            u98Var.setSelectorType(9);
            u98Var.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i2 = 9;
            } else {
                i2 = i;
            }
            u98Var.setSelectorType(i2);
            if (i == 3) {
                u98Var.setSelectorRadius(0);
            } else {
                u98Var.setSelectorRadius(6);
            }
        }
        bwe.l(u98Var, 20, this.W, wueVar);
        wf2 wf2Var = new wf2((ViewGroup) this, (byte) 9);
        this.x = wf2Var;
        u98Var.setLayoutManager(wf2Var);
        u98Var.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        u98Var.setClipToPadding(false);
        u98Var.setDrawSelectorBehind(true);
        qma qmaVar = new qma(this, context, (byte) 5);
        this.y = qmaVar;
        qmaVar.C(z);
        u98Var.setAdapter(qmaVar);
        u98Var.setOnItemClickListener(new nrf(this));
        u98Var.setOnItemLongClickListener(new nrf(this));
        u98Var.setOnScrollListener(new pma(this, (byte) 22));
        if (i != 9) {
            if (i == 10) {
                i4 = 1;
                i3 = -1;
            } else {
                addView(u98Var, g2i.c(-1.0f, -1));
                return;
            }
        } else {
            i3 = -1;
            i4 = 1;
        }
        addView(u98Var, g2i.e(-2, i3, i4));
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.K == -1) {
            this.K = i;
        }
        this.f0.put(size, i);
        this.g0.put(i, size);
        int i2 = this.K;
        if (i2 != -1 && i2 == i) {
            this.J = size;
        }
        ?? obj = new Object();
        obj.a = i;
        obj.b = charSequence;
        int i3 = this.L;
        this.L = dd8.v(this.r << 1, obj.a(this.c), i3);
        arrayList.add(obj);
    }

    public final void b() {
        this.y.f();
        if (this.v0) {
            requestLayout();
        }
    }

    public final void c(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.c0 = z;
        int i = 0;
        u98 u98Var = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < u98Var.getChildCount()) {
                ViewPropertyAnimator animate = u98Var.getChildAt(i).animate();
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f4);
                if (z) {
                    f5 = 0.0f;
                } else {
                    f5 = 1.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f5);
                if (z) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                scaleX.scaleY(f6).setInterpolator(t43.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < u98Var.getChildCount()) {
                View childAt = u98Var.getChildAt(i);
                if (z) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                childAt.setScaleX(f);
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                childAt.setScaleY(f2);
                if (z) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                childAt.setAlpha(f3);
                i++;
            }
            if (!z) {
                f7 = 0.0f;
            }
            this.d0 = f7;
        }
        invalidate();
    }

    public final void d() {
        this.h.clear();
        this.f0.clear();
        this.g0.clear();
        this.h0.clear();
        this.i0.clear();
        this.L = 0;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rc9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        u98 u98Var = this.w;
        if (view == u98Var) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.c0;
            float f = this.d0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.d0 = f2;
                    if (f2 > 1.0f) {
                        this.d0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.d0 = f3;
                if (f3 < 0.0f) {
                    this.d0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (u98Var.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.N && this.P == -1) {
                rc9 N2 = u98Var.N(this.J);
                if (N2 != null) {
                    rrf rrfVar = (rrf) N2.a;
                    i3 = rrfVar.b;
                    M = (int) (rrfVar.getX() + ((rrfVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = u98Var.N(K0)) != null) {
                    if (this.N) {
                        i = this.k0;
                        i2 = this.J;
                    } else {
                        i = this.J;
                        i2 = this.P;
                    }
                    SparseIntArray sparseIntArray = this.i0;
                    int i7 = sparseIntArray.get(i);
                    int i8 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.h0;
                    int i9 = sparseIntArray2.get(i);
                    int i10 = sparseIntArray2.get(i2);
                    if (this.M != 0) {
                        M = pm.M(this.r) + ((int) (((i8 - i7) * this.O) + i7));
                    } else {
                        M = pm.M(this.r) + (((int) (((i8 - i7) * this.O) + i7)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.O) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (u98Var.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) pm.V1(f4, f4, f6);
                        i4 = (int) pm.V1(this.t0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.M / 2.0f;
                        int M2 = (measuredHeight / 2) - pm.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - pm.M(12.5f)) - f7), M2, (int) (pm.M(12.5f) + x + i4 + f7), pm.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(pm.p * 4.0f)) + (measuredHeight - Math.round(pm.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(pm.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int q1 = ave.q1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(q1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = pm.P;
                float M3 = pm.M(26.0f) / 2.0f;
                rectF.set(x - pm.M(12.0f), f8 - M3, pm.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.R != i && i >= 0 && i < arrayList.size()) {
            this.R = i;
            u98 u98Var = this.w;
            if (u98Var.getVisibility() != 8 && u98Var.getMeasuredWidth() != 0) {
                u98Var.E0(i);
            } else {
                pm.i3(new y9f(this, i, (byte) 4), 100L);
            }
        }
    }

    public final void f(int i, int i2) {
        boolean z;
        int i3 = this.J;
        if (i3 < i2) {
            z = true;
        } else {
            z = false;
        }
        this.R = -1;
        this.k0 = i3;
        this.l0 = this.K;
        srf srfVar = this.H;
        if (srfVar != null) {
            srfVar.D0();
        }
        this.J = i2;
        this.K = i;
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.N) {
            this.N = false;
        }
        this.j0 = 0.0f;
        this.O = 0.0f;
        this.N = true;
        setEnabled(false);
        srf srfVar2 = this.H;
        if (srfVar2 != null) {
            srfVar2.b(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new fbb(this, (byte) 22));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(t43.f);
        this.o0.addListener(new msa(this, (byte) 29));
        this.o0.start();
    }

    public void g(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.J = i;
        SparseIntArray sparseIntArray = this.f0;
        this.K = sparseIntArray.get(i);
        if (f > 0.0f) {
            srf srfVar = this.H;
            if (srfVar != null) {
                srfVar.D0();
            }
            this.P = i2;
            this.Q = sparseIntArray.get(i2);
        } else {
            this.P = -1;
            this.Q = -1;
        }
        this.O = f;
        this.w.n1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.P = -1;
            this.Q = -1;
            this.J = i2;
            this.K = sparseIntArray.get(i2);
        }
        srf srfVar2 = this.H;
        if (srfVar2 != null) {
            srfVar2.p();
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.O;
    }

    public int getCurrentPosition() {
        return this.J;
    }

    public int getCurrentTabId() {
        return this.K;
    }

    public int getFirstTabId() {
        return this.f0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.k0;
    }

    public Drawable getSelectorDrawable() {
        return this.S;
    }

    public rb9 getTabsContainer() {
        return this.w;
    }

    public final void h(float f, int i) {
        int i2 = this.g0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.P = i2;
                this.Q = i;
            } else {
                this.P = -1;
                this.Q = -1;
            }
            this.O = f;
            this.w.n1();
            invalidate();
            e(i2);
            if (f >= 1.0f) {
                this.P = -1;
                this.Q = -1;
                this.J = i2;
                this.K = i;
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4, int i5) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.a0 = i5;
        this.S.setColor(ave.u0(i, this.n0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                pm.r(this.m0);
                this.N = false;
                setEnabled(true);
                srf srfVar = this.H;
                if (srfVar != null) {
                    srfVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int v;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        boolean z = this.v0;
        ArrayList arrayList = this.h;
        if (z) {
            if (arrayList.isEmpty()) {
                v = 0;
            } else {
                v = dd8.v(7.0f, pm.M(7.0f) + this.L, paddingRight);
            }
            if (View.MeasureSpec.getMode(i) != 0) {
                v = Math.min(v, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(v, 1073741824);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - pm.M(7.0f)) - pm.M(7.0f);
            int i5 = this.M;
            if (arrayList.size() != 1 && (i4 = this.I) != 9 && i4 != 10) {
                int i6 = this.L;
                if (i6 < size) {
                    i3 = (size - i6) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.M = i3;
            } else {
                this.M = 0;
                i3 = 0;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.i0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.h0;
            sparseIntArray2.clear();
            int M = pm.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((qrf) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M);
                M += pm.M(this.r << 1) + a + this.M;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.s) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimationIdicatorProgress(float f) {
        this.O = f;
        this.w.n1();
        invalidate();
        srf srfVar = this.H;
        if (srfVar != null) {
            srfVar.a(f);
        }
    }

    public void setBlurredBackground(cn0 cn0Var) {
        this.w0 = cn0Var;
        setBackground(cn0Var);
    }

    public void setDelegate(srf srfVar) {
        this.H = srfVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(sjf sjfVar) {
        this.b = sjfVar;
    }

    public void setPreTabClick(sjf sjfVar) {
        this.p0 = sjfVar;
    }

    public void setReordering(boolean z) {
        u98 u98Var;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        if (z && this.r0 == null) {
            this.r0 = new cy5(new o30(this, (byte) 9));
        }
        if (this.q0 && this.s0 == null) {
            prf prfVar = new prf(this);
            this.s0 = prfVar;
            prfVar.m = false;
            prfVar.C = false;
            prfVar.o(t43.h);
            this.s0.n(350L);
        }
        cy5 cy5Var = this.r0;
        prf prfVar2 = null;
        u98 u98Var2 = this.w;
        if (cy5Var != null) {
            if (z) {
                u98Var = u98Var2;
            } else {
                u98Var = null;
            }
            cy5Var.h(u98Var);
        }
        if (z) {
            prfVar2 = this.s0;
        }
        u98Var2.setItemAnimator(prfVar2);
        pm.e0(u98Var2, new va(this, z, (byte) 9));
    }

    public void setWrapContent(boolean z) {
        if (this.v0 == z) {
            return;
        }
        this.v0 = z;
        requestLayout();
    }

    @Override
    public final void updateColors() {
        cn0 cn0Var = this.w0;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ave.u0(this.T, this.n0));
        }
        u98 u98Var = this.w;
        if (u98Var != null) {
            u98Var.n1();
            u98Var.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
