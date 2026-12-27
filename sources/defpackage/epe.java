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
public class epe extends FrameLayout implements hrd {
    public static final int x0 = 0;
    public dpe H;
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
    public khe b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final d93 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final d3b m0;
    public boolean n;
    public final krd n0;
    public ValueAnimator o0;
    public khe p0;
    public boolean q0;
    public int r;
    public e76 r0;
    public boolean s;
    public ape s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final tda w;
    public eo0 w0;
    public final uj2 x;
    public final ma2 y;

    public epe(int i, krd krdVar, Context context, boolean z) {
        super(context);
        float f;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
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
        this.T = ord.pi;
        this.U = ord.oi;
        this.V = ord.ni;
        this.W = ord.qi;
        this.a0 = ord.m8;
        this.e0 = d93.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new d3b(this, (byte) 15);
        this.u0 = new Paint(1);
        this.n0 = krdVar;
        this.I = i;
        de9.o(textPaint2, an.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        de9.o(textPaint, an.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(an.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(ord.u0(this.T, krdVar));
        if (i == -2) {
            float O = an.O(13.0f);
            z2 = true;
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
            i2 = 3;
        } else {
            z2 = true;
            float O2 = an.O(3.0f);
            i2 = 3;
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        tda tdaVar = new tda((byte) 8, context, this);
        this.w = tdaVar;
        tdaVar.setOverScrollMode(2);
        if (z) {
            tdaVar.setItemAnimator(null);
        } else {
            ((lh3) tdaVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            tdaVar.setSelectorType(9);
            tdaVar.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i3 = 9;
            } else {
                i3 = i;
            }
            tdaVar.setSelectorType(i3);
            if (i == i2) {
                tdaVar.setSelectorRadius(0);
            } else {
                tdaVar.setSelectorRadius(6);
            }
        }
        qsd.l(tdaVar, 20, this.W, krdVar);
        uj2 uj2Var = new uj2((ViewGroup) this, (byte) 9);
        this.x = uj2Var;
        tdaVar.setLayoutManager(uj2Var);
        tdaVar.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
        tdaVar.setClipToPadding(false);
        tdaVar.setDrawSelectorBehind(z2);
        ma2 ma2Var = new ma2(this, context, (byte) 17);
        this.y = ma2Var;
        ma2Var.C(z);
        tdaVar.setAdapter(ma2Var);
        tdaVar.setOnItemClickListener(new yoe(this));
        tdaVar.setOnItemLongClickListener(new yoe(this));
        tdaVar.setOnScrollListener(new ncb(this, (byte) 15));
        if (i != 9) {
            if (i == 10) {
                i5 = 1;
                i4 = -1;
            } else {
                addView(tdaVar, tzg.c(-1.0f, -1));
                return;
            }
        } else {
            i4 = -1;
            i5 = 1;
        }
        addView(tdaVar, tzg.e(-2, i4, i5));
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
        this.L = de9.v(this.r << 1, obj.a(this.c), i3);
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
        tda tdaVar = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < tdaVar.getChildCount()) {
                ViewPropertyAnimator animate = tdaVar.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(d93.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < tdaVar.getChildCount()) {
                View childAt = tdaVar.getChildAt(i);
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
        pp9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        tda tdaVar = this.w;
        if (view == tdaVar) {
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
            int alpha = (int) (tdaVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.N && this.P == -1) {
                pp9 N2 = tdaVar.N(this.J);
                if (N2 != null) {
                    cpe cpeVar = (cpe) N2.a;
                    i3 = cpeVar.b;
                    M = (int) (cpeVar.getX() + ((cpeVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = tdaVar.N(K0)) != null) {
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
                        M = an.M(this.r) + ((int) (((i8 - i7) * this.O) + i7));
                    } else {
                        M = an.M(this.r) + (((int) (((i8 - i7) * this.O) + i7)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.O) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (tdaVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) an.V1(f4, f4, f6);
                        i4 = (int) an.V1(this.t0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.M / 2.0f;
                        int M2 = (measuredHeight / 2) - an.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - an.M(12.5f)) - f7), M2, (int) (an.M(12.5f) + x + i4 + f7), an.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(an.p * 4.0f)) + (measuredHeight - Math.round(an.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(an.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int q1 = ord.q1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(q1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = an.P;
                float M3 = an.M(26.0f) / 2.0f;
                rectF.set(x - an.M(12.0f), f8 - M3, an.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.R != i && i >= 0 && i < arrayList.size()) {
            this.R = i;
            tda tdaVar = this.w;
            if (tdaVar.getVisibility() != 8 && tdaVar.getMeasuredWidth() != 0) {
                tdaVar.E0(i);
            } else {
                an.i3(new hhe(this, i, (byte) 1), 100L);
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
        dpe dpeVar = this.H;
        if (dpeVar != null) {
            dpeVar.T1();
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
        dpe dpeVar2 = this.H;
        if (dpeVar2 != null) {
            dpeVar2.d(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new yrb(this, (byte) 22));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(d93.f);
        this.o0.addListener(new wcb(this, (byte) 28));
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
            dpe dpeVar = this.H;
            if (dpeVar != null) {
                dpeVar.T1();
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
        dpe dpeVar2 = this.H;
        if (dpeVar2 != null) {
            dpeVar2.k();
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

    public oo9 getTabsContainer() {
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
        this.S.setColor(ord.u0(i, this.n0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                an.r(this.m0);
                this.N = false;
                setEnabled(true);
                dpe dpeVar = this.H;
                if (dpeVar != null) {
                    dpeVar.a(1.0f);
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
                v = de9.v(7.0f, an.M(7.0f) + this.L, paddingRight);
            }
            if (View.MeasureSpec.getMode(i) != 0) {
                v = Math.min(v, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(v, 1073741824);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - an.M(7.0f)) - an.M(7.0f);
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
            int M = an.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((bpe) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M);
                M += an.M(this.r << 1) + a + this.M;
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
        dpe dpeVar = this.H;
        if (dpeVar != null) {
            dpeVar.a(f);
        }
    }

    public void setBlurredBackground(eo0 eo0Var) {
        this.w0 = eo0Var;
        setBackground(eo0Var);
    }

    public void setDelegate(dpe dpeVar) {
        this.H = dpeVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(khe kheVar) {
        this.b = kheVar;
    }

    public void setPreTabClick(khe kheVar) {
        this.p0 = kheVar;
    }

    public void setReordering(boolean z) {
        tda tdaVar;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        if (z && this.r0 == null) {
            this.r0 = new e76(new i40(this, (byte) 9));
        }
        if (this.q0 && this.s0 == null) {
            ape apeVar = new ape(this);
            this.s0 = apeVar;
            apeVar.m = false;
            apeVar.C = false;
            apeVar.o(d93.h);
            this.s0.n(350L);
        }
        e76 e76Var = this.r0;
        ape apeVar2 = null;
        tda tdaVar2 = this.w;
        if (e76Var != null) {
            if (z) {
                tdaVar = tdaVar2;
            } else {
                tdaVar = null;
            }
            e76Var.h(tdaVar);
        }
        if (z) {
            apeVar2 = this.s0;
        }
        tdaVar2.setItemAnimator(apeVar2);
        an.e0(tdaVar2, new va((byte) 9, this, z));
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
        eo0 eo0Var = this.w0;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ord.u0(this.T, this.n0));
        }
        tda tdaVar = this.w;
        if (tdaVar != null) {
            tdaVar.n1();
            tdaVar.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
