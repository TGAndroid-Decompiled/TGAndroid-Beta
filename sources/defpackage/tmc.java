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
public class tmc extends FrameLayout implements qrb {
    public static final int t0 = 0;
    public smc E;
    public final int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public float L;
    public int M;
    public int N;
    public int O;
    public final GradientDrawable P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public float a;
    public float a0;
    public hgc b;
    public final v43 b0;
    public final TextPaint c;
    public final SparseIntArray c0;
    public final TextPaint d;
    public final SparseIntArray d0;
    public final TextPaint e;
    public final SparseIntArray e0;
    public final Paint f;
    public final SparseIntArray f0;
    public float g0;
    public final ArrayList h;
    public int h0;
    public int i0;
    public final mqa j0;
    public final trb k0;
    public ValueAnimator l0;
    public hgc m0;
    public boolean n;
    public boolean n0;
    public pw5 o0;
    public pmc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public jl0 s0;
    public final yz9 w;
    public final yf2 x;
    public final s20 y;

    public tmc(int i, trb trbVar, Context context, boolean z) {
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
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.Q = xrb.xi;
        this.R = xrb.wi;
        this.S = xrb.vi;
        this.T = xrb.yi;
        this.U = xrb.s8;
        this.b0 = v43.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new mqa(this, (byte) 13);
        this.r0 = new Paint(1);
        this.k0 = trbVar;
        this.F = i;
        jl9.o(textPaint2, hl.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        jl9.o(textPaint, hl.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(hl.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(xrb.v0(this.Q, trbVar));
        if (i == -2) {
            float O = hl.O(13.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
        } else {
            float O2 = hl.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        yz9 yz9Var = new yz9((byte) 7, context, this);
        this.w = yz9Var;
        yz9Var.setOverScrollMode(2);
        if (z) {
            yz9Var.setItemAnimator(null);
        } else {
            ((lc3) yz9Var.getItemAnimator()).C = false;
        }
        if (i == -2) {
            yz9Var.setSelectorType(9);
            yz9Var.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i2 = 9;
            } else {
                i2 = i;
            }
            yz9Var.setSelectorType(i2);
            if (i == 3) {
                yz9Var.setSelectorRadius(0);
            } else {
                yz9Var.setSelectorRadius(6);
            }
        }
        vsb.l(yz9Var, 20, this.T, trbVar);
        yf2 yf2Var = new yf2((ViewGroup) this, (byte) 9);
        this.x = yf2Var;
        yz9Var.setLayoutManager(yf2Var);
        yz9Var.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
        yz9Var.setClipToPadding(false);
        yz9Var.setDrawSelectorBehind(true);
        s20 s20Var = new s20(this, context, (byte) 18);
        this.y = s20Var;
        s20Var.C(z);
        yz9Var.setAdapter(s20Var);
        yz9Var.setOnItemClickListener(new nmc(this));
        yz9Var.setOnItemLongClickListener(new nmc(this));
        yz9Var.setOnScrollListener(new c8b(this, (byte) 9));
        if (i != 9) {
            if (i == 10) {
                i4 = 1;
                i3 = -1;
            } else {
                addView(yz9Var, rwe.c(-1.0f, -1));
                return;
            }
        } else {
            i3 = -1;
            i4 = 1;
        }
        addView(yz9Var, rwe.e(-2, i3, i4));
    }

    public final void a(int i, CharSequence charSequence) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size == 0 && this.H == -1) {
            this.H = i;
        }
        this.c0.put(size, i);
        this.d0.put(i, size);
        int i2 = this.H;
        if (i2 != -1 && i2 == i) {
            this.G = size;
        }
        ?? obj = new Object();
        obj.a = i;
        obj.b = charSequence;
        int i3 = this.I;
        this.I = jl9.v(this.r << 1, obj.a(this.c), i3);
        arrayList.add(obj);
    }

    public final void b(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.W = z;
        int i = 0;
        yz9 yz9Var = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < yz9Var.getChildCount()) {
                ViewPropertyAnimator animate = yz9Var.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(v43.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < yz9Var.getChildCount()) {
                View childAt = yz9Var.getChildAt(i);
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
            this.a0 = f7;
        }
        invalidate();
    }

    public final void c() {
        this.h.clear();
        this.c0.clear();
        this.d0.clear();
        this.e0.clear();
        this.f0.clear();
        this.I = 0;
    }

    public final void d(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.O != i && i >= 0 && i < arrayList.size()) {
            this.O = i;
            yz9 yz9Var = this.w;
            if (yz9Var.getVisibility() != 8 && yz9Var.getMeasuredWidth() != 0) {
                yz9Var.B0(i);
            } else {
                hl.e3(new yg7(this, i, (byte) 25), 100L);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ub9 L;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        yz9 yz9Var = this.w;
        if (view == yz9Var) {
            int measuredHeight = getMeasuredHeight();
            boolean z = this.W;
            float f = this.a0;
            if (z) {
                if (f != 1.0f) {
                    float f2 = f + 0.1f;
                    this.a0 = f2;
                    if (f2 > 1.0f) {
                        this.a0 = 1.0f;
                    }
                    invalidate();
                }
            } else if (f != 0.0f) {
                float f3 = f - 0.12f;
                this.a0 = f3;
                if (f3 < 0.0f) {
                    this.a0 = 0.0f;
                }
                invalidate();
            }
            int alpha = (int) (yz9Var.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.K && this.M == -1) {
                ub9 L2 = yz9Var.L(this.G);
                if (L2 != null) {
                    rmc rmcVar = (rmc) L2.a;
                    i3 = rmcVar.b;
                    M = (int) (rmcVar.getX() + ((rmcVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (L = yz9Var.L(K0)) != null) {
                    if (this.K) {
                        i = this.h0;
                        i2 = this.G;
                    } else {
                        i = this.G;
                        i2 = this.M;
                    }
                    SparseIntArray sparseIntArray = this.f0;
                    int i7 = sparseIntArray.get(i);
                    int i8 = sparseIntArray.get(i2);
                    SparseIntArray sparseIntArray2 = this.e0;
                    int i9 = sparseIntArray2.get(i);
                    int i10 = sparseIntArray2.get(i2);
                    if (this.J != 0) {
                        M = hl.M(this.r) + ((int) (((i8 - i7) * this.L) + i7));
                    } else {
                        M = hl.M(this.r) + (((int) (((i8 - i7) * this.L) + i7)) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.L) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (yz9Var.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) hl.S1(f4, f4, f6);
                        i4 = (int) hl.S1(this.q0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.J / 2.0f;
                        int M2 = (measuredHeight / 2) - hl.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - hl.M(12.5f)) - f7), M2, (int) (hl.M(12.5f) + x + i4 + f7), hl.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.a0 * Math.round(hl.p * 4.0f)) + (measuredHeight - Math.round(hl.p * 4.0f))), i4 + x, (int) ((this.a0 * Math.round(hl.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = xrb.p1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = hl.P;
                float M3 = hl.M(26.0f) / 2.0f;
                rectF.set(x - hl.M(12.0f), f8 - M3, hl.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i, int i2) {
        boolean z;
        int i3 = this.G;
        if (i3 < i2) {
            z = true;
        } else {
            z = false;
        }
        this.O = -1;
        this.h0 = i3;
        this.i0 = this.H;
        smc smcVar = this.E;
        if (smcVar != null) {
            smcVar.V();
        }
        this.G = i2;
        this.H = i;
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.K) {
            this.K = false;
        }
        this.g0 = 0.0f;
        this.L = 0.0f;
        this.K = true;
        setEnabled(false);
        smc smcVar2 = this.E;
        if (smcVar2 != null) {
            smcVar2.c(i2, z);
        }
        d(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new o3c(this, (byte) 6));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(v43.f);
        this.l0.addListener(new mqb(this, (byte) 16));
        this.l0.start();
    }

    public void f(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.G = i;
        SparseIntArray sparseIntArray = this.c0;
        this.H = sparseIntArray.get(i);
        if (f > 0.0f) {
            smc smcVar = this.E;
            if (smcVar != null) {
                smcVar.V();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.k1();
        invalidate();
        d(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        smc smcVar2 = this.E;
        if (smcVar2 != null) {
            smcVar2.d();
        }
    }

    public final void g(float f, int i) {
        int i2 = this.d0.get(i, -1);
        if (i2 >= 0) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f > 0.0f) {
                this.M = i2;
                this.N = i;
            } else {
                this.M = -1;
                this.N = -1;
            }
            this.L = f;
            this.w.k1();
            invalidate();
            d(i2);
            if (f >= 1.0f) {
                this.M = -1;
                this.N = -1;
                this.G = i2;
                this.H = i;
            }
        }
    }

    public float getAnimatingIndicatorProgress() {
        return this.L;
    }

    public int getCurrentPosition() {
        return this.G;
    }

    public int getCurrentTabId() {
        return this.H;
    }

    public int getFirstTabId() {
        return this.c0.get(0, 0);
    }

    public int getPreviousPosition() {
        return this.h0;
    }

    public Drawable getSelectorDrawable() {
        return this.P;
    }

    public ra9 getTabsContainer() {
        return this.w;
    }

    public final void h(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(xrb.v0(i, this.k0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.V != i5) {
            this.V = i5;
            this.O = -1;
            if (this.K) {
                hl.r(this.j0);
                this.K = false;
                setEnabled(true);
                smc smcVar = this.E;
                if (smcVar != null) {
                    smcVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            int size = (View.MeasureSpec.getSize(i) - hl.M(7.0f)) - hl.M(7.0f);
            int i5 = this.J;
            if (arrayList.size() != 1 && (i4 = this.F) != 9 && i4 != 10) {
                int i6 = this.I;
                if (i6 < size) {
                    i3 = (size - i6) / arrayList.size();
                } else {
                    i3 = 0;
                }
                this.J = i3;
            } else {
                this.J = 0;
                i3 = 0;
            }
            if (i5 != i3) {
                this.s = true;
                this.y.f();
                this.s = false;
            }
            SparseIntArray sparseIntArray = this.f0;
            sparseIntArray.clear();
            SparseIntArray sparseIntArray2 = this.e0;
            sparseIntArray2.clear();
            int M = hl.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((qmc) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.J / 2) + M);
                M += hl.M(this.r << 1) + a + this.J;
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
        this.L = f;
        this.w.k1();
        invalidate();
        smc smcVar = this.E;
        if (smcVar != null) {
            smcVar.a(f);
        }
    }

    public void setBlurredBackground(jl0 jl0Var) {
        this.s0 = jl0Var;
        setBackground(jl0Var);
    }

    public void setDelegate(smc smcVar) {
        this.E = smcVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.k1();
        invalidate();
    }

    public void setOnTabLongClick(hgc hgcVar) {
        this.b = hgcVar;
    }

    public void setPreTabClick(hgc hgcVar) {
        this.m0 = hgcVar;
    }

    public void setReordering(boolean z) {
        yz9 yz9Var;
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        if (z && this.o0 == null) {
            this.o0 = new pw5(new r10(this, (byte) 9));
        }
        if (this.n0 && this.p0 == null) {
            pmc pmcVar = new pmc(this);
            this.p0 = pmcVar;
            pmcVar.m = false;
            pmcVar.C = false;
            pmcVar.o(v43.h);
            this.p0.n(350L);
        }
        pw5 pw5Var = this.o0;
        pmc pmcVar2 = null;
        yz9 yz9Var2 = this.w;
        if (pw5Var != null) {
            if (z) {
                yz9Var = yz9Var2;
            } else {
                yz9Var = null;
            }
            pw5Var.h(yz9Var);
        }
        if (z) {
            pmcVar2 = this.p0;
        }
        yz9Var2.setItemAnimator(pmcVar2);
        hl.e0(yz9Var2, new sa((byte) 8, this, z));
    }

    @Override
    public final void updateColors() {
        jl0 jl0Var = this.s0;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(xrb.v0(this.Q, this.k0));
        }
        yz9 yz9Var = this.w;
        if (yz9Var != null) {
            yz9Var.k1();
            yz9Var.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
