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
public final class ct9 extends to9 implements rle, xje, dp9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final e75 M;
    public final lo7 N;
    public final ArrayList O;
    public final HashMap P;
    public jza Q;
    public yr9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final sn b0;
    public int c0;
    public int d0;
    public float e0;
    public boolean f0;
    public float g0;
    public float h0;
    public int i0;
    public int j0;
    public int k0;
    public VelocityTracker l0;
    public ValueAnimator m0;
    public final ule n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final cp9 w;
    public final ImageView x;
    public final ImageView y;

    public ct9(Context context, ule uleVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && apa.f()) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new sn(this, 0L, 320L, i63.h);
        this.n0 = new ArrayList();
        this.o0 = ane.b;
        this.p0 = new Path();
        this.n = uleVar;
        setWillNotDraw(false);
        f(0, nm.M(6.0f), 0, nm.M(4.0f));
        cp9 cp9Var = new cp9(context, uleVar, new h39(this, (byte) 8));
        this.w = cp9Var;
        addView(cp9Var.a, euh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            e75 e75Var = new e75(new a75());
            this.M = e75Var;
            e75Var.l(nm.M(24.0f));
            this.N = new Object();
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231581);
        addView(g, euh.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new zs9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, euh.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new zs9(this, (byte) 2));
        updateColors();
    }

    private jza getSpoilerEffect() {
        jza jzaVar = null;
        if (this.S) {
            jza jzaVar2 = this.Q;
            if (jzaVar2 != null && jzaVar2.i) {
                this.Q = null;
            } else {
                jzaVar = jzaVar2;
            }
            if (jzaVar == null) {
                jza e = jza.e(this);
                this.Q = e;
                return e;
            }
        }
        return jzaVar;
    }

    private void settle(float f) {
        int i;
        int i2;
        int size = this.H.size();
        if (f >= 0.0f || this.d0 >= size - 1) {
            i = -1;
            if (f <= 0.0f || this.d0 <= 0) {
                float f2 = this.e0;
                if (f2 <= 0.5f || this.d0 >= size - 1) {
                    if (f2 >= -0.5f || this.d0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i3 = i + this.d0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, i3 - i2);
            this.m0 = ofFloat;
            ofFloat.setDuration(220L);
            this.m0.setInterpolator(i63.h);
            this.m0.addUpdateListener(new h09(this, (byte) 16));
            this.m0.addListener(new qo(this, i3, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i32 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i32 - i2);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(i63.h);
        this.m0.addUpdateListener(new h09(this, (byte) 16));
        this.m0.addListener(new qo(this, i32, (byte) 9));
        this.m0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.re));
        hashSet.add(Integer.valueOf(yle.fg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return nm.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        ule uleVar = this.n;
        int i = this.o0;
        int i2 = ane.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = yle.u0(yle.X5, uleVar);
                if (getBackground() instanceof nq9) {
                    ((nq9) getBackground()).a(u0);
                }
                int s = yle.s(u0, yle.u0(yle.c6, uleVar));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Drawable drawable = (Drawable) arrayList.get(i3);
                    if (drawable instanceof RippleDrawable) {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                            ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                            if (shapeDrawable.getPaint().getColor() != u0) {
                                shapeDrawable.getPaint().setColor(u0);
                                rippleDrawable.setColor(ColorStateList.valueOf(s));
                                rippleDrawable.invalidateSelf();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.I.contains(view)) {
            nm0 nm0Var = this.a;
            if (nm0Var == null) {
                size = 0;
            } else {
                size = nm0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.p0);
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
        if (this.L && Build.VERSION.SDK_INT >= 31) {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e75 e75Var = this.M;
            in0 in0Var = new in0(e75Var, e75Var, e75Var);
            in0Var.q(this.N);
            in0Var.s(nm.M(16.0f));
            this.P.put(imageView, in0Var);
        } else {
            int i = yle.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ule uleVar = this.n;
            ane.s(imageView, i, uleVar, mode);
            int i2 = yle.X5;
            qw9 X = yle.X(yle.u0(i2, uleVar), yle.s(yle.u0(i2, uleVar), yle.u0(yle.c6, uleVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new pq9(X));
        }
        u0i.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    @Override
    public wp9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void i(Canvas canvas, ImageView imageView) {
        in0 in0Var;
        if (imageView.getVisibility() != 0 || (in0Var = (in0) this.P.get(imageView)) == null) {
            return;
        }
        in0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        in0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        gn0 gn0Var = in0Var.k0;
        if (gn0Var != null) {
            gn0Var.h = true;
        }
        in0Var.draw(canvas);
    }

    public final void k(Canvas canvas) {
        int size;
        boolean z;
        int size2;
        int i;
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ct9 ct9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = ct9Var.getPaddingTop();
        int paddingLeft = ct9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (ct9Var.getWidth() - paddingLeft) - ct9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        nm0 nm0Var = ct9Var.a;
        if (nm0Var == null) {
            size = 0;
        } else {
            size = nm0Var.k.size();
        }
        if (size > 0) {
            ct9Var.p0.rewind();
            ct9Var.p0.addRoundRect(0.0f, paddingTop, max, ct9Var.T + paddingTop, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(ct9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, ct9Var.T + paddingTop);
        }
        boolean m = ct9Var.m();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList = ct9Var.H;
        if (m && arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        nm0 nm0Var2 = ct9Var.a;
        if (nm0Var2 == null) {
            size2 = 0;
        } else {
            size2 = nm0Var2.k.size();
        }
        if (size2 > 0) {
            i = nm.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = ct9Var.r;
        if (z && (((i7 = ct9Var.d0) == 0 && ct9Var.e0 < 0.0f) || (i7 == arrayList.size() - 1 && ct9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, ct9Var.T + paddingTop, paint);
        }
        int size3 = arrayList.size();
        ArrayList arrayList2 = ct9Var.K;
        if (size3 == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + ct9Var.T);
                ft9 ft9Var = (ft9) arrayList.get(0);
                ImageReceiver imageReceiver = ft9Var.b;
                if (ft9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(ft9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList.size() && i10 < arrayList2.size()) {
            ft9 ft9Var2 = (ft9) arrayList.get(i10);
            RectF rectF3 = (RectF) arrayList2.get(i10);
            if (z) {
                if (i10 == 0) {
                    i3 = i;
                } else {
                    i3 = i8;
                }
                if (i10 == arrayList.size() - i9) {
                    i4 = i;
                } else {
                    i4 = i8;
                }
                if (i10 == arrayList.size() - i9) {
                    i5 = i;
                } else {
                    i5 = i8;
                }
                if (i10 == 0) {
                    i6 = i;
                } else {
                    i6 = i8;
                }
                c = c2;
                ft9Var2.a.p0(i3, i4, i5, i6);
                ft9Var2.b.p0(i3, i4, i5, i6);
            } else {
                c = c2;
                ft9Var2.a.p0(i8, i8, i8, i8);
                ft9Var2.b.p0(i8, i8, i8, i8);
            }
            boolean c3 = ft9Var2.c();
            ImageReceiver imageReceiver2 = ft9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (ft9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = ft9Var2.d;
            c87 c87Var = ft9Var2.e;
            if (c87Var != null && c87Var.a()) {
                int M = nm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, ft9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = i9;
            }
            c87 c87Var2 = ft9Var2.e;
            if (c87Var2 != null && c87Var2.n && ft9Var2.c()) {
                jza spoilerEffect = ct9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = ft9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (ft9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, ct9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i10++;
            ct9Var = this;
            canvas2 = canvas;
            i9 = i2;
            c2 = c;
            i8 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.R != null && this.a != null) {
            List o = o();
            if (!o.isEmpty() && (o.size() != 1 || ((c87) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((c87) o.get(i)).a()) {
                    this.R.a.w2(this.a, (c87) o.get(i));
                    return;
                }
                return;
            }
            yr9 yr9Var = this.R;
            nm0 nm0Var = this.a;
            fs9 fs9Var = yr9Var.a;
            fs9Var.m4 = nm0Var;
            fs9Var.s3.t(0);
        }
    }

    public final boolean m() {
        nm0 nm0Var = this.a;
        if (nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                ft9 ft9Var = (ft9) arrayList.get(i);
                ft9Var.a.H();
                ft9Var.b.H();
                ft9Var.a();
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
        this.S = false;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l0 = null;
        }
        this.f0 = false;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            ft9 ft9Var = (ft9) arrayList.get(i);
            ft9Var.a.J();
            ft9Var.b.J();
            ft9Var.c = null;
            i++;
        }
        jza jzaVar = this.Q;
        if (jzaVar != null) {
            jzaVar.b(this);
            this.Q = null;
        }
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        e75 e75Var;
        ImageView imageView;
        ImageView imageView2;
        yje textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        k(canvas);
        sn snVar = this.b0;
        float f3 = snVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(nm.O(3.0f), 0.0f, nm.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = nm.M(5.0f) + ((getPaddingTop() + this.T) - nm.M(23.0f));
            int M4 = nm.M(4.0f) + y69.x(6.0f, size - 1, nm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = nm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (nm.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - nm.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - nm.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                q0.setAlpha((int) mob.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(nm.M(f2) + M2 + (nm.M(13.0f) * i), M3, (nm.M(1.0f) * max2) + nm.M(2.0f), q0);
            }
            canvas.restore();
        }
        yr9 yr9Var = this.R;
        if (yr9Var != null && (textSelectionHelper = yr9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (e75Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !e75Var.r) {
                    try {
                        k(e75Var.i(width, height));
                    } finally {
                        e75Var.j();
                    }
                }
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = this.O;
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
        if (snVar.i) {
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
        if (zzh.b(this.a) > 0) {
            i5 = nm.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.T);
        int M = nm.M(6.0f);
        int i8 = i7 - M;
        ImageView imageView = this.x;
        imageView.layout(i8 - imageView.getMeasuredWidth(), getPaddingTop() + M, i8, imageView.getMeasuredHeight() + getPaddingTop() + M);
        int i9 = i8 - M;
        ImageView imageView2 = this.y;
        imageView2.layout((i9 - imageView.getMeasuredWidth()) - imageView2.getMeasuredWidth(), getPaddingTop() + M, i9 - imageView.getMeasuredWidth(), imageView.getMeasuredHeight() + getPaddingTop() + M);
        List o = o();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i10 < arrayList.size()) {
                ImageView imageView3 = (ImageView) arrayList.get(i10);
                int i11 = 8;
                if (i10 < o.size() && ((c87) o.get(i10)).a != 0) {
                    ArrayList arrayList2 = this.K;
                    if (i10 < arrayList2.size()) {
                        RectF rectF = (RectF) arrayList2.get(i10);
                        if (rectF.right > 0.0f && rectF.left < max && rectF.bottom > getPaddingTop() && rectF.top < getPaddingTop() + this.T) {
                            int i12 = ((int) rectF.left) + M + paddingLeft;
                            int i13 = ((int) rectF.top) + M;
                            imageView3.layout(i12, i13, imageView3.getMeasuredWidth() + i12, imageView3.getMeasuredHeight() + i13);
                            float f = 1.0f;
                            if (this.L) {
                                if (imageView2.getVisibility() == 0) {
                                    left = imageView2.getLeft();
                                } else {
                                    left = imageView.getLeft();
                                }
                                int M2 = left - nm.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = oq1.v(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List o = o();
        while (true) {
            arrayList = this.H;
            if (arrayList.size() >= o.size()) {
                break;
            }
            ft9 ft9Var = new ft9(this, this.n);
            if (this.S) {
                ft9Var.a.H();
                ft9Var.b.H();
                ft9Var.a();
            }
            arrayList.add(ft9Var);
        }
        while (arrayList.size() > o.size()) {
            ft9 ft9Var2 = (ft9) sh4.n(1, arrayList);
            ft9Var2.a.J();
            ft9Var2.b.J();
            ft9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            ft9 ft9Var3 = (ft9) arrayList.get(i);
            ft9Var3.e = (c87) o.get(i);
            ft9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231584);
            g.setOnClickListener(new zs9(this, (byte) 0));
            addView(g, euh.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) sh4.n(1, arrayList2);
            removeView(view);
            this.O.remove(view);
            this.P.remove(view);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                c87 c87Var = ((ft9) arrayList.get(i2)).e;
                if (c87Var != null && c87Var.n) {
                    return;
                }
            }
            this.Q.b(this);
            this.Q = null;
        }
    }

    public final void q(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (this.H.size() >= 2) {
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
            if (m()) {
                i = 2131231585;
            } else {
                i = 2131231582;
            }
            if (i == this.c0) {
                return;
            }
            this.c0 = i;
            if (z) {
                nm.Q3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = yle.re;
        ule uleVar = this.n;
        this.r.setColor(yle.u0(i, uleVar));
        this.s.setColor(yle.u0(yle.fg, uleVar));
        cp9 cp9Var = this.w;
        if (cp9Var != null) {
            cp9Var.a();
        }
    }
}
