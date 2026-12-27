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
public final class r0a extends fw9 implements hrd, ppd, pw9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final fb5 M;
    public final vqh N;
    public final ArrayList O;
    public final HashMap P;
    public q8b Q;
    public nz9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final go b0;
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
    public final krd n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final ow9 w;
    public final ImageView x;
    public final ImageView y;

    public r0a(Context context, krd krdVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && pxa.f()) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new go(this, 0L, 320L, d93.h);
        this.n0 = new ArrayList();
        this.o0 = qsd.b;
        this.p0 = new Path();
        this.n = krdVar;
        setWillNotDraw(false);
        f(0, an.M(6.0f), 0, an.M(4.0f));
        ow9 ow9Var = new ow9(context, krdVar, new kc5(this, (byte) 28));
        this.w = ow9Var;
        addView(ow9Var.a, tzg.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            fb5 fb5Var = new fb5(new bb5());
            this.M = fb5Var;
            fb5Var.m(an.M(24.0f));
            this.N = new vqh((byte) 25);
        }
        ImageView h = h();
        this.x = h;
        h.setImageResource(2131231581);
        addView(h, tzg.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        h.setOnClickListener(new o0a(this, (byte) 1));
        ImageView h2 = h();
        this.y = h2;
        h2.setVisibility(8);
        addView(h2, tzg.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        h2.setOnClickListener(new o0a(this, (byte) 2));
        updateColors();
    }

    private q8b getSpoilerEffect() {
        q8b q8bVar = null;
        if (this.S) {
            q8b q8bVar2 = this.Q;
            if (q8bVar2 != null && q8bVar2.i) {
                this.Q = null;
            } else {
                q8bVar = q8bVar2;
            }
            if (q8bVar == null) {
                q8b e = q8b.e(this);
                this.Q = e;
                return e;
            }
        }
        return q8bVar;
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
            this.m0.setInterpolator(d93.h);
            this.m0.addUpdateListener(new d79(this, (byte) 16));
            this.m0.addListener(new dp(this, i3, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i32 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i32 - i2);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(d93.h);
        this.m0.addUpdateListener(new d79(this, (byte) 16));
        this.m0.addListener(new dp(this, i32, (byte) 9));
        this.m0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.re));
        hashSet.add(Integer.valueOf(ord.fg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return an.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        krd krdVar = this.n;
        int i = this.o0;
        int i2 = qsd.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = ord.u0(ord.X5, krdVar);
                if (getBackground() instanceof by9) {
                    ((by9) getBackground()).a(u0);
                }
                int s = ord.s(u0, ord.u0(ord.c6, krdVar));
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
                mk4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.I.contains(view)) {
            jn0 jn0Var = this.a;
            if (jn0Var == null) {
                size = 0;
            } else {
                size = jn0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.p0);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    @Override
    public ix9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public jn0 getRow() {
        return this.a;
    }

    public final ImageView h() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (this.L && Build.VERSION.SDK_INT >= 31) {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            fb5 fb5Var = this.M;
            eo0 eo0Var = new eo0(fb5Var, fb5Var, fb5Var);
            eo0Var.q(this.N);
            eo0Var.s(an.M(16.0f));
            this.P.put(imageView, eo0Var);
        } else {
            int i = ord.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            krd krdVar = this.n;
            qsd.s(imageView, i, krdVar, mode);
            int i2 = ord.X5;
            e4a X = ord.X(ord.u0(i2, krdVar), ord.s(ord.u0(i2, krdVar), ord.u0(ord.c6, krdVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new dy9(X));
        }
        m6h.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    public final void j(Canvas canvas, ImageView imageView) {
        eo0 eo0Var;
        if (imageView.getVisibility() != 0 || (eo0Var = (eo0) this.P.get(imageView)) == null) {
            return;
        }
        eo0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        eo0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        co0 co0Var = eo0Var.k0;
        if (co0Var != null) {
            co0Var.h = true;
        }
        eo0Var.draw(canvas);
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
        r0a r0aVar = this;
        Canvas canvas2 = canvas;
        int paddingTop = r0aVar.getPaddingTop();
        int paddingLeft = r0aVar.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (r0aVar.getWidth() - paddingLeft) - r0aVar.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        jn0 jn0Var = r0aVar.a;
        if (jn0Var == null) {
            size = 0;
        } else {
            size = jn0Var.k.size();
        }
        if (size > 0) {
            r0aVar.p0.rewind();
            r0aVar.p0.addRoundRect(0.0f, paddingTop, max, r0aVar.T + paddingTop, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(r0aVar.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, r0aVar.T + paddingTop);
        }
        boolean m = r0aVar.m();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList = r0aVar.H;
        if (m && arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        jn0 jn0Var2 = r0aVar.a;
        if (jn0Var2 == null) {
            size2 = 0;
        } else {
            size2 = jn0Var2.k.size();
        }
        if (size2 > 0) {
            i = an.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = r0aVar.r;
        if (z && (((i7 = r0aVar.d0) == 0 && r0aVar.e0 < 0.0f) || (i7 == arrayList.size() - 1 && r0aVar.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, r0aVar.T + paddingTop, paint);
        }
        int size3 = arrayList.size();
        ArrayList arrayList2 = r0aVar.K;
        if (size3 == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = an.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + r0aVar.T);
                u0a u0aVar = (u0a) arrayList.get(0);
                ImageReceiver imageReceiver = u0aVar.b;
                if (u0aVar.b()) {
                    imageReceiver.j0(rectF2);
                    imageReceiver.setAlpha(u0aVar.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList.size() && i10 < arrayList2.size()) {
            u0a u0aVar2 = (u0a) arrayList.get(i10);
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
                u0aVar2.a.q0(i3, i4, i5, i6);
                u0aVar2.b.q0(i3, i4, i5, i6);
            } else {
                c = c2;
                u0aVar2.a.q0(i8, i8, i8, i8);
                u0aVar2.b.q0(i8, i8, i8, i8);
            }
            boolean c3 = u0aVar2.c();
            ImageReceiver imageReceiver2 = u0aVar2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.h0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (u0aVar2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = u0aVar2.d;
            sd7 sd7Var = u0aVar2.e;
            if (sd7Var != null && sd7Var.a()) {
                int M = an.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, u0aVar2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = i9;
            }
            sd7 sd7Var2 = u0aVar2.e;
            if (sd7Var2 != null && sd7Var2.n && u0aVar2.c()) {
                q8b spoilerEffect = r0aVar.getSpoilerEffect();
                ImageReceiver imageReceiver3 = u0aVar2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (u0aVar2.b()) {
                    imageReceiver3.j0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, r0aVar, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i10++;
            r0aVar = this;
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
            if (!o.isEmpty() && (o.size() != 1 || ((sd7) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((sd7) o.get(i)).a()) {
                    this.R.a.w2(this.a, (sd7) o.get(i));
                    return;
                }
                return;
            }
            nz9 nz9Var = this.R;
            jn0 jn0Var = this.a;
            uz9 uz9Var = nz9Var.a;
            uz9Var.m4 = jn0Var;
            uz9Var.s3.L(0);
        }
    }

    public final boolean m() {
        jn0 jn0Var = this.a;
        if (jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0a.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                u0a u0aVar = (u0a) arrayList.get(i);
                u0aVar.a.H();
                u0aVar.b.H();
                u0aVar.a();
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
            u0a u0aVar = (u0a) arrayList.get(i);
            u0aVar.a.J();
            u0aVar.b.J();
            u0aVar.c = null;
            i++;
        }
        q8b q8bVar = this.Q;
        if (q8bVar != null) {
            q8bVar.b(this);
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
        fb5 fb5Var;
        ImageView imageView;
        ImageView imageView2;
        qpd textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        k(canvas);
        go goVar = this.b0;
        float f3 = goVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(an.O(3.0f), 0.0f, an.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = an.M(5.0f) + ((getPaddingTop() + this.T) - an.M(23.0f));
            int M4 = an.M(4.0f) + de9.x(6.0f, size - 1, an.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = an.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (an.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - an.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - an.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                q0.setAlpha((int) ayb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(an.M(f2) + M2 + (an.M(13.0f) * i), M3, (an.M(1.0f) * max2) + an.M(2.0f), q0);
            }
            canvas.restore();
        }
        nz9 nz9Var = this.R;
        if (nz9Var != null && (textSelectionHelper = nz9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (fb5Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !fb5Var.r) {
                    try {
                        k(fb5Var.j(width, height));
                    } finally {
                        fb5Var.k();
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
                        j(canvas, imageView3);
                    }
                    i2++;
                }
                j(canvas, imageView);
                j(canvas, imageView2);
            }
        }
        if (goVar.i) {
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
        if (r5h.b(this.a) > 0) {
            i5 = an.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.T);
        int M = an.M(6.0f);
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
                if (i10 < o.size() && ((sd7) o.get(i10)).a != 0) {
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
                                int M2 = left - an.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = xr1.v(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0a.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0a.onTouchEvent(android.view.MotionEvent):boolean");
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
            u0a u0aVar = new u0a(this, this.n);
            if (this.S) {
                u0aVar.a.H();
                u0aVar.b.H();
                u0aVar.a();
            }
            arrayList.add(u0aVar);
        }
        while (arrayList.size() > o.size()) {
            u0a u0aVar2 = (u0a) kl4.n(1, arrayList);
            u0aVar2.a.J();
            u0aVar2.b.J();
            u0aVar2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            u0a u0aVar3 = (u0a) arrayList.get(i);
            u0aVar3.e = (sd7) o.get(i);
            u0aVar3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView h = h();
            h.setImageResource(2131231584);
            h.setOnClickListener(new o0a(this, (byte) 0));
            addView(h, tzg.e(32, 32, 51));
            arrayList2.add(h);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) kl4.n(1, arrayList2);
            removeView(view);
            this.O.remove(view);
            this.P.remove(view);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sd7 sd7Var = ((u0a) arrayList.get(i2)).e;
                if (sd7Var != null && sd7Var.n) {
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
                an.Q3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = ord.re;
        krd krdVar = this.n;
        this.r.setColor(ord.u0(i, krdVar));
        this.s.setColor(ord.u0(ord.fg, krdVar));
        ow9 ow9Var = this.w;
        if (ow9Var != null) {
            ow9Var.a();
        }
    }
}
