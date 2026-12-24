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
public class nwc extends FrameLayout implements h0c {
    public static final int u0 = 0;
    public mwc E;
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
    public wpc b;
    public final a73 b0;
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
    public final uva j0;
    public final k0c k0;
    public ValueAnimator l0;
    public wpc m0;
    public boolean n;
    public boolean n0;
    public m16 o0;
    public jwc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public qm0 t0;
    public final r6a w;
    public final wh2 x;
    public final o82 y;

    public nwc(int i, k0c k0cVar, Context context, boolean z) {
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
        this.H = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.Q = p0c.pi;
        this.R = p0c.oi;
        this.S = p0c.ni;
        this.T = p0c.qi;
        this.U = p0c.m8;
        this.b0 = a73.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new uva(this, (byte) 15);
        this.r0 = new Paint(1);
        this.k0 = k0cVar;
        this.F = i;
        nu9.p(textPaint2, bm.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        nu9.p(textPaint, bm.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(bm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(p0c.u0(this.Q, k0cVar));
        if (i == -2) {
            float O = bm.O(13.0f);
            z2 = true;
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, O, O, O, O});
            i2 = 3;
        } else {
            z2 = true;
            float O2 = bm.O(3.0f);
            i2 = 3;
            gradientDrawable.setCornerRadii(new float[]{O2, O2, O2, O2, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        setHorizontalScrollBarEnabled(false);
        r6a r6aVar = new r6a((byte) 8, context, this);
        this.w = r6aVar;
        r6aVar.setOverScrollMode(2);
        if (z) {
            r6aVar.setItemAnimator(null);
        } else {
            ((qe3) r6aVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            r6aVar.setSelectorType(9);
            r6aVar.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i3 = 9;
            } else {
                i3 = i;
            }
            r6aVar.setSelectorType(i3);
            if (i == i2) {
                r6aVar.setSelectorRadius(0);
            } else {
                r6aVar.setSelectorRadius(6);
            }
        }
        r1c.l(r6aVar, 20, this.T, k0cVar);
        wh2 wh2Var = new wh2((ViewGroup) this, (byte) 9);
        this.x = wh2Var;
        r6aVar.setLayoutManager(wh2Var);
        r6aVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        r6aVar.setClipToPadding(false);
        r6aVar.setDrawSelectorBehind(z2);
        o82 o82Var = new o82(this, context, (byte) 17);
        this.y = o82Var;
        o82Var.C(z);
        r6aVar.setAdapter(o82Var);
        r6aVar.setOnItemClickListener(new hwc(this));
        r6aVar.setOnItemLongClickListener(new hwc(this));
        r6aVar.setOnScrollListener(new kab(this, (byte) 14));
        if (i != 9) {
            if (i == 10) {
                i5 = 1;
                i4 = -1;
            } else {
                addView(r6aVar, o6f.c(-1.0f, -1));
                return;
            }
        } else {
            i4 = -1;
            i5 = 1;
        }
        addView(r6aVar, o6f.e(-2, i4, i5));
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
        this.I = nu9.w(this.r << 1, obj.a(this.c), i3);
        arrayList.add(obj);
    }

    public final void b() {
        this.y.f();
        if (this.s0) {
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
        this.W = z;
        int i = 0;
        r6a r6aVar = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < r6aVar.getChildCount()) {
                ViewPropertyAnimator animate = r6aVar.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(a73.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < r6aVar.getChildCount()) {
                View childAt = r6aVar.getChildAt(i);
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

    public final void d() {
        this.h.clear();
        this.c0.clear();
        this.d0.clear();
        this.e0.clear();
        this.f0.clear();
        this.I = 0;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cj9 N;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        r6a r6aVar = this.w;
        if (view == r6aVar) {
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
            int alpha = (int) (r6aVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.K && this.M == -1) {
                cj9 N2 = r6aVar.N(this.G);
                if (N2 != null) {
                    lwc lwcVar = (lwc) N2.a;
                    i3 = lwcVar.b;
                    M = (int) (lwcVar.getX() + ((lwcVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (N = r6aVar.N(K0)) != null) {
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
                        M = bm.M(this.r) + ((int) (((i8 - i7) * this.L) + i7));
                    } else {
                        M = bm.M(this.r) + (((int) (((i8 - i7) * this.L) + i7)) - (sparseIntArray.get(K0) - N.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.L) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (r6aVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) bm.V1(f4, f4, f6);
                        i4 = (int) bm.V1(this.q0, f5, this.a);
                    }
                    if (i11 == -2) {
                        float f7 = this.J / 2.0f;
                        int M2 = (measuredHeight / 2) - bm.M(14.0f);
                        gradientDrawable.setBounds((int) ((x - bm.M(12.5f)) - f7), M2, (int) (bm.M(12.5f) + x + i4 + f7), bm.M(28.0f) + M2);
                        gradientDrawable.setAlpha(31);
                        gradientDrawable.draw(canvas);
                        return drawChild;
                    }
                    gradientDrawable.setBounds(x, (int) ((this.a0 * Math.round(bm.p * 4.0f)) + (measuredHeight - Math.round(bm.p * 4.0f))), i4 + x, (int) ((this.a0 * Math.round(bm.p * 4.0f)) + measuredHeight));
                    gradientDrawable.draw(canvas);
                    return drawChild;
                }
                int p1 = p0c.p1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(p1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = bm.P;
                float M3 = bm.M(26.0f) / 2.0f;
                rectF.set(x - bm.M(12.0f), f8 - M3, bm.M(12.0f) + x + i4, f8 + M3);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            }
        }
        return drawChild;
    }

    public final void e(int i) {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty() && this.O != i && i >= 0 && i < arrayList.size()) {
            this.O = i;
            r6a r6aVar = this.w;
            if (r6aVar.getVisibility() != 8 && r6aVar.getMeasuredWidth() != 0) {
                r6aVar.E0(i);
            } else {
                bm.h3(new tpc(this, i, (byte) 1), 100L);
            }
        }
    }

    public final void f(int i, int i2) {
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
        mwc mwcVar = this.E;
        if (mwcVar != null) {
            mwcVar.K();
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
        mwc mwcVar2 = this.E;
        if (mwcVar2 != null) {
            mwcVar2.c(i2, z);
        }
        e(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new wlb(this, (byte) 19));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(a73.f);
        this.l0.addListener(new eeb(this, (byte) 25));
        this.l0.start();
    }

    public void g(float f, int i, int i2) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.G = i;
        SparseIntArray sparseIntArray = this.c0;
        this.H = sparseIntArray.get(i);
        if (f > 0.0f) {
            mwc mwcVar = this.E;
            if (mwcVar != null) {
                mwcVar.K();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.n1();
        invalidate();
        e(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        mwc mwcVar2 = this.E;
        if (mwcVar2 != null) {
            mwcVar2.g();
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

    public bi9 getTabsContainer() {
        return this.w;
    }

    public final void h(float f, int i) {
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
            this.w.n1();
            invalidate();
            e(i2);
            if (f >= 1.0f) {
                this.M = -1;
                this.N = -1;
                this.G = i2;
                this.H = i;
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(p0c.u0(i, this.k0));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (this.V != i5) {
            this.V = i5;
            this.O = -1;
            if (this.K) {
                bm.r(this.j0);
                this.K = false;
                setEnabled(true);
                mwc mwcVar = this.E;
                if (mwcVar != null) {
                    mwcVar.a(1.0f);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int w;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        boolean z = this.s0;
        ArrayList arrayList = this.h;
        if (z) {
            if (arrayList.isEmpty()) {
                w = 0;
            } else {
                w = nu9.w(7.0f, bm.M(7.0f) + this.I, paddingRight);
            }
            if (View.MeasureSpec.getMode(i) != 0) {
                w = Math.min(w, View.MeasureSpec.getSize(i));
            }
            i = View.MeasureSpec.makeMeasureSpec(w, 1073741824);
        }
        if (!arrayList.isEmpty()) {
            int size = ((View.MeasureSpec.getSize(i) - paddingRight) - bm.M(7.0f)) - bm.M(7.0f);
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
            int M = bm.M(7.0f);
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                int a = ((kwc) arrayList.get(i7)).a(this.c);
                sparseIntArray2.put(i7, a);
                sparseIntArray.put(i7, (this.J / 2) + M);
                M += bm.M(this.r << 1) + a + this.J;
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
        this.w.n1();
        invalidate();
        mwc mwcVar = this.E;
        if (mwcVar != null) {
            mwcVar.a(f);
        }
    }

    public void setBlurredBackground(qm0 qm0Var) {
        this.t0 = qm0Var;
        setBackground(qm0Var);
    }

    public void setDelegate(mwc mwcVar) {
        this.E = mwcVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.n1();
        invalidate();
    }

    public void setOnTabLongClick(wpc wpcVar) {
        this.b = wpcVar;
    }

    public void setPreTabClick(wpc wpcVar) {
        this.m0 = wpcVar;
    }

    public void setReordering(boolean z) {
        r6a r6aVar;
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        if (z && this.o0 == null) {
            this.o0 = new m16(new z20(this, (byte) 9));
        }
        if (this.n0 && this.p0 == null) {
            jwc jwcVar = new jwc(this);
            this.p0 = jwcVar;
            jwcVar.m = false;
            jwcVar.C = false;
            jwcVar.o(a73.h);
            this.p0.n(350L);
        }
        m16 m16Var = this.o0;
        jwc jwcVar2 = null;
        r6a r6aVar2 = this.w;
        if (m16Var != null) {
            if (z) {
                r6aVar = r6aVar2;
            } else {
                r6aVar = null;
            }
            m16Var.h(r6aVar);
        }
        if (z) {
            jwcVar2 = this.p0;
        }
        r6aVar2.setItemAnimator(jwcVar2);
        bm.e0(r6aVar2, new va((byte) 9, this, z));
    }

    public void setWrapContent(boolean z) {
        if (this.s0 == z) {
            return;
        }
        this.s0 = z;
        requestLayout();
    }

    @Override
    public final void updateColors() {
        qm0 qm0Var = this.t0;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(p0c.u0(this.Q, this.k0));
        }
        r6a r6aVar = this.w;
        if (r6aVar != null) {
            r6aVar.n1();
            r6aVar.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
