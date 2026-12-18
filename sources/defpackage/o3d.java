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
public class o3d extends FrameLayout implements c6c {
    public static final int x0 = 0;
    public n3d H;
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
    public svc b;
    public int b0;
    public final TextPaint c;
    public boolean c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public final i83 e0;
    public final Paint f;
    public final SparseIntArray f0;
    public final SparseIntArray g0;
    public final ArrayList h;
    public final SparseIntArray h0;
    public final SparseIntArray i0;
    public float j0;
    public int k0;
    public int l0;
    public final x1b m0;
    public boolean n;
    public final f6c n0;
    public ValueAnimator o0;
    public svc p0;
    public boolean q0;
    public int r;
    public e66 r0;
    public boolean s;
    public k3d s0;
    public float t0;
    public final Paint u0;
    public boolean v0;
    public final mca w;
    public hn0 w0;
    public final zi2 x;
    public final w92 y;

    public o3d(int i, f6c f6cVar, Context context, boolean z) {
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
        this.T = j6c.pi;
        this.U = j6c.oi;
        this.V = j6c.ni;
        this.W = j6c.qi;
        this.a0 = j6c.m8;
        this.e0 = i83.h;
        this.f0 = new SparseIntArray(5);
        this.g0 = new SparseIntArray(5);
        this.h0 = new SparseIntArray(5);
        this.i0 = new SparseIntArray(5);
        this.m0 = new x1b(this, (byte) 14);
        this.u0 = new Paint(1);
        this.n0 = f6cVar;
        this.I = i;
        le9.p(textPaint2, cm.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        le9.p(textPaint, cm.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(cm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.S = gradientDrawable;
        gradientDrawable.setColor(j6c.u0(this.T, f6cVar));
        if (i == -2) {
            float O = cm.O(13.0f);
            z2 = true;
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
            i2 = 3;
        } else {
            z2 = true;
            float O2 = cm.O(3.0f);
            i2 = 3;
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        mca mcaVar = new mca((byte) 8, context, this);
        this.w = mcaVar;
        mcaVar.setOverScrollMode(2);
        if (z) {
            mcaVar.setItemAnimator(null);
        } else {
            ((pg3) mcaVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            mcaVar.setSelectorType(9);
            mcaVar.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i3 = 9;
            } else {
                i3 = i;
            }
            mcaVar.setSelectorType(i3);
            if (i == i2) {
                mcaVar.setSelectorRadius(0);
            } else {
                mcaVar.setSelectorRadius(6);
            }
        }
        m7c.l(mcaVar, 20, this.W, f6cVar);
        zi2 zi2Var = new zi2((ViewGroup) this, (byte) 9);
        this.x = zi2Var;
        mcaVar.setLayoutManager(zi2Var);
        mcaVar.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
        mcaVar.setClipToPadding(false);
        mcaVar.setDrawSelectorBehind(z2);
        w92 w92Var = new w92(this, context, (byte) 17);
        this.y = w92Var;
        w92Var.C(z);
        mcaVar.setAdapter(w92Var);
        mcaVar.setOnItemClickListener(new i3d(this));
        mcaVar.setOnItemLongClickListener(new i3d(this));
        mcaVar.setOnScrollListener(new kgb(this, (byte) 13));
        if (i != 9) {
            if (i == 10) {
                i5 = 1;
                i4 = -1;
            } else {
                addView(mcaVar, zdf.c(-1.0f, -1));
                return;
            }
        } else {
            i4 = -1;
            i5 = 1;
        }
        addView(mcaVar, zdf.e(-2, i4, i5));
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
        this.L = le9.w(this.r << 1, obj.a(this.c), i3);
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
        mca mcaVar = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < mcaVar.getChildCount()) {
                ViewPropertyAnimator animate = mcaVar.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(i83.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < mcaVar.getChildCount()) {
                View childAt = mcaVar.getChildAt(i);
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
        co9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        mca mcaVar = this.w;
        if (view == mcaVar) {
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
            int alpha = (int) (mcaVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.S;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.N && this.P == -1) {
                co9 N2 = mcaVar.N(this.J);
                if (N2 != null) {
                    m3d m3dVar = (m3d) N2.a;
                    i3 = m3dVar.b;
                    M = (int) (m3dVar.getX() + ((m3dVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = mcaVar.N(K0)) != null) {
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
                        M = cm.M(this.r) + ((int) (((i8 - i7) * this.O) + i7));
                    } else {
                        M = cm.M(this.r) + (((int) (((i8 - i7) * this.O) + i7)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.O) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (mcaVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.I;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.t0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) cm.U1(f4, f4, f6);
                        i4 = (int) cm.U1(this.t0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.M / 2.0f;
                        int M2 = (measuredHeight / 2) - cm.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - cm.M(12.5f)) - f7), M2, (int) (cm.M(12.5f) + x + i4 + f7), cm.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.d0 * Math.round(cm.p * 4.0f)) + (measuredHeight - Math.round(cm.p * 4.0f))), i4 + x, (int) ((this.d0 * Math.round(cm.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = j6c.p1(0.15f, this.c.getColor());
                Paint paint = this.u0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = cm.P;
                float M3 = cm.M(26.0f) / 2.0f;
                rectF.set(x - cm.M(12.0f), f8 - M3, cm.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.R != i && i >= 0 && i < arrayList.size()) {
            this.R = i;
            mca mcaVar = this.w;
            if (mcaVar.getVisibility() != 8 && mcaVar.getMeasuredWidth() != 0) {
                mcaVar.E0(i);
            } else {
                cm.g3(new pvc(this, i, (byte) 1), 100L);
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
        n3d n3dVar = this.H;
        if (n3dVar != null) {
            n3dVar.S();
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
        n3d n3dVar2 = this.H;
        if (n3dVar2 != null) {
            n3dVar2.d(i2, z);
        }
        e(this.J);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new grb(this, (byte) 20));
        this.o0.setDuration(250L);
        this.o0.setInterpolator(i83.f);
        this.o0.addListener(new ckb(this, (byte) 25));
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
            n3d n3dVar = this.H;
            if (n3dVar != null) {
                n3dVar.S();
            }
            this.P = i2;
            this.Q = sparseIntArray.get(i2);
        } else {
            this.P = -1;
            this.Q = -1;
        }
        this.O = f;
        this.w.m1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.P = -1;
            this.Q = -1;
            this.J = i2;
            this.K = sparseIntArray.get(i2);
        }
        n3d n3dVar2 = this.H;
        if (n3dVar2 != null) {
            n3dVar2.f();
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

    public bn9 getTabsContainer() {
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
            this.w.m1();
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
        this.S.setColor(j6c.u0(i, this.n0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.b0 != i5) {
            this.b0 = i5;
            this.R = -1;
            if (this.N) {
                cm.r(this.m0);
                this.N = false;
                setEnabled(true);
                n3d n3dVar = this.H;
                if (n3dVar != null) {
                    n3dVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        boolean z = this.v0;
        ArrayList arrayList = this.h;
        if (z) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cm.M(7.0f) + cm.M(7.0f) + this.L;
            }
            if (View.MeasureSpec.getMode(i) != 0) {
                M = Math.min(M, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(M, 1073741824);
        }
        if (!arrayList.isEmpty()) {
            int size = (View.MeasureSpec.getSize(i) - cm.M(7.0f)) - cm.M(7.0f);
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
            int M2 = cm.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((l3d) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.M / 2) + M2);
                M2 += cm.M(this.r << 1) + a + this.M;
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
        this.w.m1();
        invalidate();
        n3d n3dVar = this.H;
        if (n3dVar != null) {
            n3dVar.a(f);
        }
    }

    public void setBlurredBackground(hn0 hn0Var) {
        this.w0 = hn0Var;
        setBackground(hn0Var);
    }

    public void setDelegate(n3d n3dVar) {
        this.H = n3dVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.m1();
        invalidate();
    }

    public void setOnTabLongClick(svc svcVar) {
        this.b = svcVar;
    }

    public void setPreTabClick(svc svcVar) {
        this.p0 = svcVar;
    }

    public void setReordering(boolean z) {
        mca mcaVar;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        if (z && this.r0 == null) {
            this.r0 = new e66(new j30(this, (byte) 9));
        }
        if (this.q0 && this.s0 == null) {
            k3d k3dVar = new k3d(this);
            this.s0 = k3dVar;
            k3dVar.m = false;
            k3dVar.C = false;
            k3dVar.o(i83.h);
            this.s0.n(350L);
        }
        e66 e66Var = this.r0;
        k3d k3dVar2 = null;
        mca mcaVar2 = this.w;
        if (e66Var != null) {
            if (z) {
                mcaVar = mcaVar2;
            } else {
                mcaVar = null;
            }
            e66Var.h(mcaVar);
        }
        if (z) {
            k3dVar2 = this.s0;
        }
        mcaVar2.setItemAnimator(k3dVar2);
        cm.e0(mcaVar2, new va((byte) 9, this, z));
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
        hn0 hn0Var = this.w0;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.S;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(j6c.u0(this.T, this.n0));
        }
        mca mcaVar = this.w;
        if (mcaVar != null) {
            mcaVar.m1();
            mcaVar.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
