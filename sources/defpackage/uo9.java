package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class uo9 extends jk9 implements otb, xrb, tk9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final a35 J;
    public final gl2 K;
    public final ArrayList L;
    public final HashMap M;
    public dva N;
    public qn9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final tm V;
    public int W;
    public int a0;
    public float b0;
    public boolean c0;
    public float d0;
    public float e0;
    public int f0;
    public int g0;
    public int h0;
    public VelocityTracker i0;
    public ValueAnimator j0;
    public final ArrayList k0;
    public int l0;
    private final Path m0;
    public final rtb n;
    public final Paint r;
    public final Paint s;
    public final sk9 w;
    public final ImageView x;
    public final ImageView y;

    public uo9(Context context, rtb rtbVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && lka.f()) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new tm(this, 0L, 320L, j63.h);
        this.k0 = new ArrayList();
        this.l0 = uub.b;
        this.m0 = new Path();
        this.n = rtbVar;
        setWillNotDraw(false);
        f(0, ol.M(6.0f), 0, ol.M(4.0f));
        sk9 sk9Var = new sk9(context, rtbVar, new fw8(this, (byte) 8));
        this.w = sk9Var;
        addView(sk9Var.a, sye.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            a35 a35Var = new a35(new x25());
            this.J = a35Var;
            a35Var.l(ol.M(24.0f));
            this.K = new gl2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231578);
        addView(g, sye.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new ro9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, sye.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new ro9(this, (byte) 2));
        updateColors();
    }

    private dva getSpoilerEffect() {
        dva dvaVar = null;
        if (this.P) {
            dva dvaVar2 = this.N;
            if (dvaVar2 != null && dvaVar2.i) {
                this.N = null;
            } else {
                dvaVar = dvaVar2;
            }
            if (dvaVar == null) {
                dva e = dva.e(this);
                this.N = e;
                return e;
            }
        }
        return dvaVar;
    }

    private void settle(float f) {
        int i;
        int i2;
        int size = this.E.size();
        if (f >= 0.0f || this.a0 >= size - 1) {
            i = -1;
            if (f <= 0.0f || this.a0 <= 0) {
                float f2 = this.b0;
                if (f2 <= 0.5f || this.a0 >= size - 1) {
                    if (f2 >= -0.5f || this.a0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i3 = i + this.a0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, i3 - i2);
            this.j0 = ofFloat;
            ofFloat.setDuration(220L);
            this.j0.setInterpolator(j63.h);
            this.j0.addUpdateListener(new o89(this, (byte) 6));
            this.j0.addListener(new pn(this, i3, (byte) 9));
            this.j0.start();
        }
        i = 1;
        int i32 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i32 - i2);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(j63.h);
        this.j0.addUpdateListener(new o89(this, (byte) 6));
        this.j0.addListener(new pn(this, i32, (byte) 9));
        this.j0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.xe));
        hashSet.add(Integer.valueOf(wtb.lg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return ol.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        rtb rtbVar = this.n;
        int i = this.l0;
        int i2 = uub.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int v0 = wtb.v0(wtb.d6, rtbVar);
                if (getBackground() instanceof dm9) {
                    ((dm9) getBackground()).a(v0);
                }
                int v = wtb.v(v0, wtb.v0(wtb.i6, rtbVar));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Drawable drawable = (Drawable) arrayList.get(i3);
                    if (drawable instanceof RippleDrawable) {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                            ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                            if (shapeDrawable.getPaint().getColor() != v0) {
                                shapeDrawable.getPaint().setColor(v0);
                                rippleDrawable.setColor(ColorStateList.valueOf(v));
                                rippleDrawable.invalidateSelf();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.F.contains(view)) {
            jl0 jl0Var = this.a;
            if (jl0Var == null) {
                size = 0;
            } else {
                size = jl0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.m0.rewind();
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.m0);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final ImageView g() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (this.I && Build.VERSION.SDK_INT >= 31) {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            a35 a35Var = this.J;
            gm0 gm0Var = new gm0(a35Var, a35Var, a35Var);
            gm0Var.q(this.K);
            gm0Var.s(ol.M(16.0f));
            this.M.put(imageView, gm0Var);
        } else {
            int i = wtb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            rtb rtbVar = this.n;
            uub.s(imageView, i, rtbVar, mode);
            int i2 = wtb.d6;
            eg0 Z = wtb.Z(wtb.v0(i2, rtbVar), wtb.v(wtb.v0(i2, rtbVar), wtb.v0(wtb.i6, rtbVar)), 20, 20);
            this.k0.add(Z);
            imageView.setBackground(new fm9(Z));
        }
        d5f.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override
    public ml9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public jl0 getRow() {
        return this.a;
    }

    public final void i(Canvas canvas, ImageView imageView) {
        gm0 gm0Var;
        if (imageView.getVisibility() != 0 || (gm0Var = (gm0) this.M.get(imageView)) == null) {
            return;
        }
        gm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        gm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        em0 em0Var = gm0Var.h0;
        if (em0Var != null) {
            em0Var.h = true;
        }
        gm0Var.draw(canvas);
    }

    public final void j(Canvas canvas) {
        int size;
        boolean z;
        int size2;
        int i;
        char c;
        int i2;
        ArrayList arrayList;
        er5 er5Var;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        uo9 uo9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = uo9Var.getPaddingTop();
        int paddingLeft = uo9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (uo9Var.getWidth() - paddingLeft) - uo9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        jl0 jl0Var = uo9Var.a;
        if (jl0Var == null) {
            size = 0;
        } else {
            size = jl0Var.k.size();
        }
        if (size > 0) {
            uo9Var.m0.rewind();
            uo9Var.m0.addRoundRect(0.0f, paddingTop, max, uo9Var.Q + paddingTop, ol.M(8.0f), ol.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(uo9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, uo9Var.Q + paddingTop);
        }
        boolean n = uo9Var.n();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList2 = uo9Var.E;
        if (n && arrayList2.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        jl0 jl0Var2 = uo9Var.a;
        if (jl0Var2 == null) {
            size2 = 0;
        } else {
            size2 = jl0Var2.k.size();
        }
        if (size2 > 0) {
            i = ol.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = uo9Var.r;
        if (z && (((i7 = uo9Var.a0) == 0 && uo9Var.b0 < 0.0f) || (i7 == arrayList2.size() - 1 && uo9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, uo9Var.Q + paddingTop, paint);
        }
        int size3 = arrayList2.size();
        er5 er5Var2 = null;
        ArrayList arrayList3 = uo9Var.H;
        if (size3 == 1 && arrayList3.size() == 1) {
            RectF rectF = (RectF) arrayList3.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = ol.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + uo9Var.Q);
                xo9 xo9Var = (xo9) arrayList2.get(0);
                ImageReceiver imageReceiver = xo9Var.b;
                if (xo9Var.b()) {
                    imageReceiver.k0(rectF2);
                    imageReceiver.setAlpha(xo9Var.a.i1);
                    imageReceiver.h(canvas2, null);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList2.size() && i10 < arrayList3.size()) {
            xo9 xo9Var2 = (xo9) arrayList2.get(i10);
            RectF rectF3 = (RectF) arrayList3.get(i10);
            if (z) {
                if (i10 == 0) {
                    i3 = i;
                } else {
                    i3 = i8;
                }
                if (i10 == arrayList2.size() - i9) {
                    i4 = i;
                } else {
                    i4 = i8;
                }
                if (i10 == arrayList2.size() - i9) {
                    i5 = i;
                } else {
                    i5 = i8;
                }
                c = c2;
                if (i10 == 0) {
                    i6 = i;
                } else {
                    i6 = i8;
                }
                xo9Var2.a.r0(i3, i4, i5, i6);
                xo9Var2.b.r0(i3, i4, i5, i6);
            } else {
                c = c2;
                xo9Var2.a.r0(i8, i8, i8, i8);
                xo9Var2.b.r0(i8, i8, i8, i8);
            }
            boolean c3 = xo9Var2.c();
            ImageReceiver imageReceiver2 = xo9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.i0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (xo9Var2.c()) {
                imageReceiver2.h(canvas2, er5Var2);
            }
            RadialProgress2 radialProgress2 = xo9Var2.d;
            m47 m47Var = xo9Var2.e;
            if (m47Var != null && m47Var.a()) {
                int M = ol.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.p(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.o(true, xo9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = 1;
            }
            m47 m47Var2 = xo9Var2.e;
            if (m47Var2 != null && m47Var2.n && xo9Var2.c()) {
                dva spoilerEffect = uo9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = xo9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (xo9Var2.b()) {
                    imageReceiver3.k0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    er5Var = null;
                    imageReceiver3.h(canvas2, null);
                } else {
                    er5Var = null;
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    arrayList = arrayList3;
                    spoilerEffect.c(canvas2, uo9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                } else {
                    arrayList = arrayList3;
                }
                canvas.restore();
            } else {
                arrayList = arrayList3;
                er5Var = null;
            }
            i10++;
            uo9Var = this;
            canvas2 = canvas;
            arrayList3 = arrayList;
            i9 = i2;
            er5Var2 = er5Var;
            c2 = c;
            i8 = 0;
        }
        canvas.restore();
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void l(int i) {
        if (this.O != null && this.a != null) {
            List o = o();
            if (!o.isEmpty() && (o.size() != 1 || ((m47) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((m47) o.get(i)).a()) {
                    this.O.a.u2(this.a, (m47) o.get(i));
                    return;
                }
                return;
            }
            qn9 qn9Var = this.O;
            jl0 jl0Var = this.a;
            xn9 xn9Var = qn9Var.a;
            xn9Var.j4 = jl0Var;
            xn9Var.p3.c(0);
        }
    }

    public final boolean n() {
        jl0 jl0Var = this.a;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                xo9 xo9Var = (xo9) arrayList.get(i);
                xo9Var.a.I();
                xo9Var.b.I();
                xo9Var.a();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.P = false;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        VelocityTracker velocityTracker = this.i0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.i0 = null;
        }
        this.c0 = false;
        while (true) {
            ArrayList arrayList = this.E;
            if (i >= arrayList.size()) {
                break;
            }
            xo9 xo9Var = (xo9) arrayList.get(i);
            xo9Var.a.K();
            xo9Var.b.K();
            xo9Var.c = null;
            i++;
        }
        dva dvaVar = this.N;
        if (dvaVar != null) {
            dvaVar.b(this);
            this.N = null;
        }
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a35 a35Var;
        ImageView imageView;
        ImageView imageView2;
        yrb textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        j(canvas);
        tm tmVar = this.V;
        float f3 = tmVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(ol.O(3.0f), 0.0f, ol.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = ol.M(5.0f) + ((getPaddingTop() + this.Q) - ol.M(23.0f));
            int M4 = ol.M(4.0f) + cn9.y(6.0f, size - 1, ol.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = ol.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (ol.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - ol.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - ol.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                n0.setAlpha((int) ttb.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(ol.M(f2) + M2 + (ol.M(13.0f) * i), M3, (ol.M(1.0f) * max2) + ol.M(2.0f), n0);
            }
            canvas.restore();
        }
        qn9 qn9Var = this.O;
        if (qn9Var != null && (textSelectionHelper = qn9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (a35Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !a35Var.r) {
                    try {
                        j(a35Var.i(width, height));
                    } finally {
                        a35Var.j();
                    }
                }
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = this.L;
                    int size2 = arrayList2.size();
                    imageView = this.y;
                    imageView2 = this.x;
                    if (i2 >= size2) {
                        break;
                    }
                    ImageView imageView3 = (ImageView) arrayList2.get(i2);
                    if (imageView3 != imageView2 && imageView3 != imageView) {
                        i(canvas, imageView3);
                    }
                    i2++;
                }
                i(canvas, imageView);
                i(canvas, imageView2);
            }
        }
        if (tmVar.i) {
            requestLayout();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int left;
        int measuredWidth;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i6 = i3 - i;
        int max = Math.max(0, (i6 - paddingLeft) - paddingRight);
        int i7 = i6 - paddingRight;
        if (k4f.b(this.a) > 0) {
            i5 = ol.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.Q);
        int M = ol.M(6.0f);
        int i8 = i7 - M;
        ImageView imageView = this.x;
        imageView.layout(i8 - imageView.getMeasuredWidth(), getPaddingTop() + M, i8, imageView.getMeasuredHeight() + getPaddingTop() + M);
        int i9 = i8 - M;
        ImageView imageView2 = this.y;
        imageView2.layout((i9 - imageView.getMeasuredWidth()) - imageView2.getMeasuredWidth(), getPaddingTop() + M, i9 - imageView.getMeasuredWidth(), imageView.getMeasuredHeight() + getPaddingTop() + M);
        List o = o();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i10 < arrayList.size()) {
                ImageView imageView3 = (ImageView) arrayList.get(i10);
                int i11 = 8;
                if (i10 < o.size() && ((m47) o.get(i10)).a != 0) {
                    ArrayList arrayList2 = this.H;
                    if (i10 < arrayList2.size()) {
                        RectF rectF = (RectF) arrayList2.get(i10);
                        if (rectF.right > 0.0f && rectF.left < max && rectF.bottom > getPaddingTop() && rectF.top < getPaddingTop() + this.Q) {
                            int i12 = ((int) rectF.left) + M + paddingLeft;
                            int i13 = ((int) rectF.top) + M;
                            imageView3.layout(i12, i13, imageView3.getMeasuredWidth() + i12, imageView3.getMeasuredHeight() + i13);
                            float f = 1.0f;
                            if (this.I) {
                                if (imageView2.getVisibility() == 0) {
                                    left = imageView2.getLeft();
                                } else {
                                    left = imageView.getLeft();
                                }
                                int M2 = left - ol.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = cq1.x(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
                                }
                            }
                            imageView3.setAlpha(f);
                            if (f > 0.01f) {
                                i11 = 0;
                            }
                            imageView3.setVisibility(i11);
                        } else {
                            imageView3.setVisibility(8);
                        }
                        i10++;
                    }
                }
                imageView3.setVisibility(8);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List o = o();
        while (true) {
            arrayList = this.E;
            if (arrayList.size() >= o.size()) {
                break;
            }
            xo9 xo9Var = new xo9(this, this.n);
            if (this.P) {
                xo9Var.a.I();
                xo9Var.b.I();
                xo9Var.a();
            }
            arrayList.add(xo9Var);
        }
        while (arrayList.size() > o.size()) {
            xo9 xo9Var2 = (xo9) ig4.l(1, arrayList);
            xo9Var2.a.K();
            xo9Var2.b.K();
            xo9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            xo9 xo9Var3 = (xo9) arrayList.get(i);
            xo9Var3.e = (m47) o.get(i);
            xo9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231581);
            g.setOnClickListener(new ro9(this, (byte) 0));
            addView(g, sye.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) ig4.l(1, arrayList2);
            removeView(view);
            this.L.remove(view);
            this.M.remove(view);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                m47 m47Var = ((xo9) arrayList.get(i2)).e;
                if (m47Var != null && m47Var.n) {
                    return;
                }
            }
            this.N.b(this);
            this.N = null;
        }
    }

    public final void q(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (this.E.size() >= 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i2 = 8;
        }
        ImageView imageView = this.y;
        imageView.setVisibility(i2);
        if (z2) {
            if (n()) {
                i = 2131231582;
            } else {
                i = 2131231579;
            }
            if (i == this.W) {
                return;
            }
            this.W = i;
            if (z) {
                ol.M3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = wtb.xe;
        rtb rtbVar = this.n;
        this.r.setColor(wtb.v0(i, rtbVar));
        this.s.setColor(wtb.v0(wtb.lg, rtbVar));
        sk9 sk9Var = this.w;
        if (sk9Var != null) {
            sk9Var.a();
        }
    }
}
