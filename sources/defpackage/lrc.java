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
public class lrc extends FrameLayout implements fwb {
    public static final int t0 = 0;
    public krc E;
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
    public alc b;
    public final t63 b0;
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
    public final fsa j0;
    public final iwb k0;
    public ValueAnimator l0;
    public alc m0;
    public boolean n;
    public boolean n0;
    public c06 o0;
    public hrc p0;
    public float q0;
    public int r;
    public final Paint r0;
    public boolean s;
    public qm0 s0;
    public final t3a w;
    public final nh2 x;
    public final a40 y;

    public lrc(int i, iwb iwbVar, Context context, boolean z) {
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
        this.Q = nwb.vi;
        this.R = nwb.ui;
        this.S = nwb.ti;
        this.T = nwb.wi;
        this.U = nwb.s8;
        this.b0 = t63.h;
        this.c0 = new SparseIntArray(5);
        this.d0 = new SparseIntArray(5);
        this.e0 = new SparseIntArray(5);
        this.f0 = new SparseIntArray(5);
        this.j0 = new fsa(this, (byte) 14);
        this.r0 = new Paint(1);
        this.k0 = iwbVar;
        this.F = i;
        op9.p(textPaint2, bm.M(13.0f));
        if (i != 9 && i != 10 && i != -2) {
            f = 15.0f;
        } else {
            f = 14.0f;
        }
        op9.p(textPaint, bm.M(f));
        textPaint3.setStyle(Paint.Style.STROKE);
        textPaint3.setStrokeCap(Paint.Cap.ROUND);
        textPaint3.setStrokeWidth(bm.M(1.5f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        this.P = gradientDrawable;
        gradientDrawable.setColor(nwb.w0(this.Q, iwbVar));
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
        t3a t3aVar = new t3a((byte) 8, context, this);
        this.w = t3aVar;
        t3aVar.setOverScrollMode(2);
        if (z) {
            t3aVar.setItemAnimator(null);
        } else {
            ((je3) t3aVar.getItemAnimator()).C = false;
        }
        if (i == -2) {
            t3aVar.setSelectorType(9);
            t3aVar.setSelectorRadius(6);
        } else {
            if (i == 10) {
                i3 = 9;
            } else {
                i3 = i;
            }
            t3aVar.setSelectorType(i3);
            if (i == i2) {
                t3aVar.setSelectorRadius(0);
            } else {
                t3aVar.setSelectorRadius(6);
            }
        }
        lxb.l(t3aVar, 20, this.T, iwbVar);
        nh2 nh2Var = new nh2((ViewGroup) this, (byte) 9);
        this.x = nh2Var;
        t3aVar.setLayoutManager(nh2Var);
        t3aVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        t3aVar.setClipToPadding(false);
        t3aVar.setDrawSelectorBehind(z2);
        a40 a40Var = new a40(this, context, (byte) 18);
        this.y = a40Var;
        a40Var.C(z);
        t3aVar.setAdapter(a40Var);
        t3aVar.setOnItemClickListener(new frc(this));
        t3aVar.setOnItemLongClickListener(new frc(this));
        t3aVar.setOnScrollListener(new c7b(this, (byte) 12));
        if (i != 9) {
            if (i == 10) {
                i5 = 1;
                i4 = -1;
            } else {
                addView(t3aVar, k1f.c(-1.0f, -1));
                return;
            }
        } else {
            i4 = -1;
            i5 = 1;
        }
        addView(t3aVar, k1f.e(-2, i4, i5));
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
        this.I = op9.w(this.r << 1, obj.a(this.c), i3);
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
        t3a t3aVar = this.w;
        float f7 = 1.0f;
        if (z2) {
            while (i < t3aVar.getChildCount()) {
                ViewPropertyAnimator animate = t3aVar.getChildAt(i).animate();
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
                scaleX.scaleY(f6).setInterpolator(t63.f).setDuration(220L).start();
                i++;
            }
        } else {
            while (i < t3aVar.getChildCount()) {
                View childAt = t3aVar.getChildAt(i);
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
            t3a t3aVar = this.w;
            if (t3aVar.getVisibility() != 8 && t3aVar.getMeasuredWidth() != 0) {
                t3aVar.C0(i);
            } else {
                bm.g3(new xkc(this, i, (byte) 1), 100L);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ig9 L;
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        boolean drawChild = super.drawChild(canvas, view, j);
        t3a t3aVar = this.w;
        if (view == t3aVar) {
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
            int alpha = (int) (t3aVar.getAlpha() * 255.0f);
            GradientDrawable gradientDrawable = this.P;
            gradientDrawable.setAlpha(alpha);
            int i5 = 0;
            if (!this.K && this.M == -1) {
                ig9 L2 = t3aVar.L(this.G);
                if (L2 != null) {
                    jrc jrcVar = (jrc) L2.a;
                    i3 = jrcVar.b;
                    M = (int) (jrcVar.getX() + ((jrcVar.getMeasuredWidth() - i3) / 2));
                    int i6 = i3;
                    i5 = M;
                    i4 = i6;
                }
                i4 = 0;
            } else {
                int K0 = this.x.K0();
                if (K0 != -1 && (L = t3aVar.L(K0)) != null) {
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
                        M = bm.M(this.r) + (((int) (((i8 - i7) * this.L) + i7)) - (sparseIntArray.get(K0) - L.a.getLeft()));
                    }
                    i3 = (int) (((i10 - i9) * this.L) + i9);
                    int i62 = i3;
                    i5 = M;
                    i4 = i62;
                }
                i4 = 0;
            }
            int x = (int) (t3aVar.getX() + i5);
            if (i4 != 0) {
                int i11 = this.F;
                if (i11 != 9 && i11 != 10) {
                    float f4 = x;
                    float f5 = i4;
                    this.q0 = f5;
                    float f6 = this.a;
                    if (f6 != 1.0f) {
                        x = (int) bm.U1(f4, f4, f6);
                        i4 = (int) bm.U1(this.q0, f5, this.a);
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
                int r1 = nwb.r1(0.15f, this.c.getColor());
                Paint paint = this.r0;
                paint.setColor(r1);
                float f8 = measuredHeight / 2.0f;
                RectF rectF = bm.P;
                float M3 = bm.M(26.0f) / 2.0f;
                rectF.set(x - bm.M(12.0f), f8 - M3, bm.M(12.0f) + x + i4, f8 + M3);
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
        krc krcVar = this.E;
        if (krcVar != null) {
            krcVar.W();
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
        krc krcVar2 = this.E;
        if (krcVar2 != null) {
            krcVar2.c(i2, z);
        }
        d(this.G);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new whb(this, (byte) 18));
        this.l0.setDuration(250L);
        this.l0.setInterpolator(t63.f);
        this.l0.addListener(new tcb(this, (byte) 24));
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
            krc krcVar = this.E;
            if (krcVar != null) {
                krcVar.W();
            }
            this.M = i2;
            this.N = sparseIntArray.get(i2);
        } else {
            this.M = -1;
            this.N = -1;
        }
        this.L = f;
        this.w.m1();
        invalidate();
        d(i);
        if (f >= 1.0f) {
            this.M = -1;
            this.N = -1;
            this.G = i2;
            this.H = sparseIntArray.get(i2);
        }
        krc krcVar2 = this.E;
        if (krcVar2 != null) {
            krcVar2.i();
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
            this.w.m1();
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

    public hf9 getTabsContainer() {
        return this.w;
    }

    public final void h(int i, int i2, int i3, int i4, int i5) {
        this.Q = i;
        this.R = i2;
        this.S = i3;
        this.T = i4;
        this.U = i5;
        this.P.setColor(nwb.w0(i, this.k0));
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
                krc krcVar = this.E;
                if (krcVar != null) {
                    krcVar.a(1.0f);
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
            int size = (View.MeasureSpec.getSize(i) - bm.M(7.0f)) - bm.M(7.0f);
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
                int a = ((irc) arrayList.get(i7)).a(this.c);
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
        this.w.m1();
        invalidate();
        krc krcVar = this.E;
        if (krcVar != null) {
            krcVar.a(f);
        }
    }

    public void setBlurredBackground(qm0 qm0Var) {
        this.s0 = qm0Var;
        setBackground(qm0Var);
    }

    public void setDelegate(krc krcVar) {
        this.E = krcVar;
    }

    public void setIsEditing(boolean z) {
        this.n = z;
        this.w.m1();
        invalidate();
    }

    public void setOnTabLongClick(alc alcVar) {
        this.b = alcVar;
    }

    public void setPreTabClick(alc alcVar) {
        this.m0 = alcVar;
    }

    public void setReordering(boolean z) {
        t3a t3aVar;
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        if (z && this.o0 == null) {
            this.o0 = new c06(new a30(this, (byte) 9));
        }
        if (this.n0 && this.p0 == null) {
            hrc hrcVar = new hrc(this);
            this.p0 = hrcVar;
            hrcVar.m = false;
            hrcVar.C = false;
            hrcVar.o(t63.h);
            this.p0.n(350L);
        }
        c06 c06Var = this.o0;
        hrc hrcVar2 = null;
        t3a t3aVar2 = this.w;
        if (c06Var != null) {
            if (z) {
                t3aVar = t3aVar2;
            } else {
                t3aVar = null;
            }
            c06Var.h(t3aVar);
        }
        if (z) {
            hrcVar2 = this.p0;
        }
        t3aVar2.setItemAnimator(hrcVar2);
        bm.e0(t3aVar2, new va((byte) 9, this, z));
    }

    @Override
    public final void updateColors() {
        qm0 qm0Var = this.s0;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        GradientDrawable gradientDrawable = this.P;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(nwb.w0(this.Q, this.k0));
        }
        t3a t3aVar = this.w;
        if (t3aVar != null) {
            t3aVar.m1();
            t3aVar.invalidate();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
