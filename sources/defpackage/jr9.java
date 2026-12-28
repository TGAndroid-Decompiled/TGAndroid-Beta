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
public final class jr9 extends an9 implements tie, bhe, kn9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final d75 M;
    public final gn7 N;
    public final ArrayList O;
    public final HashMap P;
    public oxa Q;
    public fq9 R;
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
    public final wie n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final jn9 w;
    public final ImageView x;
    public final ImageView y;

    public jr9(Context context, wie wieVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && fna.f()) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new sn(this, 0L, 320L, h63.h);
        this.n0 = new ArrayList();
        this.o0 = cke.b;
        this.p0 = new Path();
        this.n = wieVar;
        setWillNotDraw(false);
        f(0, nm.M(6.0f), 0, nm.M(4.0f));
        jn9 jn9Var = new jn9(context, wieVar, new q19(this, (byte) 8));
        this.w = jn9Var;
        addView(jn9Var.a, nqh.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            d75 d75Var = new d75(new z65());
            this.M = d75Var;
            d75Var.l(nm.M(24.0f));
            this.N = new Object();
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231581);
        addView(g, nqh.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new gr9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, nqh.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new gr9(this, (byte) 2));
        updateColors();
    }

    private oxa getSpoilerEffect() {
        oxa oxaVar = null;
        if (this.S) {
            oxa oxaVar2 = this.Q;
            if (oxaVar2 != null && oxaVar2.i) {
                this.Q = null;
            } else {
                oxaVar = oxaVar2;
            }
            if (oxaVar == null) {
                oxa e = oxa.e(this);
                this.Q = e;
                return e;
            }
        }
        return oxaVar;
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
            this.m0.setInterpolator(h63.h);
            this.m0.addUpdateListener(new py8(this, (byte) 16));
            this.m0.addListener(new qo(this, i3, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i32 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i32 - i2);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(h63.h);
        this.m0.addUpdateListener(new py8(this, (byte) 16));
        this.m0.addListener(new qo(this, i32, (byte) 9));
        this.m0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.re));
        hashSet.add(Integer.valueOf(aje.fg));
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
        wie wieVar = this.n;
        int i = this.o0;
        int i2 = cke.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = aje.u0(aje.X5, wieVar);
                if (getBackground() instanceof uo9) {
                    ((uo9) getBackground()).a(u0);
                }
                int s = aje.s(u0, aje.u0(aje.c6, wieVar));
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
                tg4.g(e, true);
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
            d75 d75Var = this.M;
            in0 in0Var = new in0(d75Var, d75Var, d75Var);
            in0Var.q(this.N);
            in0Var.s(nm.M(16.0f));
            this.P.put(imageView, in0Var);
        } else {
            int i = aje.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wie wieVar = this.n;
            cke.s(imageView, i, wieVar, mode);
            int i2 = aje.X5;
            wu9 X = aje.X(aje.u0(i2, wieVar), aje.s(aje.u0(i2, wieVar), aje.u0(aje.c6, wieVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new wo9(X));
        }
        cxh.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    @Override
    public do9 getCaptionEditText() {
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
        jr9 jr9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = jr9Var.getPaddingTop();
        int paddingLeft = jr9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (jr9Var.getWidth() - paddingLeft) - jr9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        nm0 nm0Var = jr9Var.a;
        if (nm0Var == null) {
            size = 0;
        } else {
            size = nm0Var.k.size();
        }
        if (size > 0) {
            jr9Var.p0.rewind();
            jr9Var.p0.addRoundRect(0.0f, paddingTop, max, jr9Var.T + paddingTop, nm.M(8.0f), nm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(jr9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, jr9Var.T + paddingTop);
        }
        boolean m = jr9Var.m();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList = jr9Var.H;
        if (m && arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        nm0 nm0Var2 = jr9Var.a;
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
        Paint paint = jr9Var.r;
        if (z && (((i7 = jr9Var.d0) == 0 && jr9Var.e0 < 0.0f) || (i7 == arrayList.size() - 1 && jr9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, jr9Var.T + paddingTop, paint);
        }
        int size3 = arrayList.size();
        ArrayList arrayList2 = jr9Var.K;
        if (size3 == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + jr9Var.T);
                mr9 mr9Var = (mr9) arrayList.get(0);
                ImageReceiver imageReceiver = mr9Var.b;
                if (mr9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(mr9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList.size() && i10 < arrayList2.size()) {
            mr9 mr9Var2 = (mr9) arrayList.get(i10);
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
                mr9Var2.a.p0(i3, i4, i5, i6);
                mr9Var2.b.p0(i3, i4, i5, i6);
            } else {
                c = c2;
                mr9Var2.a.p0(i8, i8, i8, i8);
                mr9Var2.b.p0(i8, i8, i8, i8);
            }
            boolean c3 = mr9Var2.c();
            ImageReceiver imageReceiver2 = mr9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (mr9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = mr9Var2.d;
            v67 v67Var = mr9Var2.e;
            if (v67Var != null && v67Var.a()) {
                int M = nm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, mr9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = i9;
            }
            v67 v67Var2 = mr9Var2.e;
            if (v67Var2 != null && v67Var2.n && mr9Var2.c()) {
                oxa spoilerEffect = jr9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = mr9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (mr9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, jr9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i10++;
            jr9Var = this;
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
            if (!o.isEmpty() && (o.size() != 1 || ((v67) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((v67) o.get(i)).a()) {
                    this.R.a.w2(this.a, (v67) o.get(i));
                    return;
                }
                return;
            }
            fq9 fq9Var = this.R;
            nm0 nm0Var = this.a;
            mq9 mq9Var = fq9Var.a;
            mq9Var.m4 = nm0Var;
            mq9Var.s3.t(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                mr9 mr9Var = (mr9) arrayList.get(i);
                mr9Var.a.H();
                mr9Var.b.H();
                mr9Var.a();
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
            mr9 mr9Var = (mr9) arrayList.get(i);
            mr9Var.a.J();
            mr9Var.b.J();
            mr9Var.c = null;
            i++;
        }
        oxa oxaVar = this.Q;
        if (oxaVar != null) {
            oxaVar.b(this);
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
        d75 d75Var;
        ImageView imageView;
        ImageView imageView2;
        che textSelectionHelper;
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
            int M4 = nm.M(4.0f) + g59.x(6.0f, size - 1, nm.M(7.0f) * size);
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
                q0.setAlpha((int) emb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(nm.M(f2) + M2 + (nm.M(13.0f) * i), M3, (nm.M(1.0f) * max2) + nm.M(2.0f), q0);
            }
            canvas.restore();
        }
        fq9 fq9Var = this.R;
        if (fq9Var != null && (textSelectionHelper = fq9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (d75Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !d75Var.r) {
                    try {
                        k(d75Var.i(width, height));
                    } finally {
                        d75Var.j();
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
        if (hwh.b(this.a) > 0) {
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
                if (i10 < o.size() && ((v67) o.get(i10)).a != 0) {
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
                                    f = mq1.v(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr9.onTouchEvent(android.view.MotionEvent):boolean");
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
            mr9 mr9Var = new mr9(this, this.n);
            if (this.S) {
                mr9Var.a.H();
                mr9Var.b.H();
                mr9Var.a();
            }
            arrayList.add(mr9Var);
        }
        while (arrayList.size() > o.size()) {
            mr9 mr9Var2 = (mr9) rh4.n(1, arrayList);
            mr9Var2.a.J();
            mr9Var2.b.J();
            mr9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            mr9 mr9Var3 = (mr9) arrayList.get(i);
            mr9Var3.e = (v67) o.get(i);
            mr9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231584);
            g.setOnClickListener(new gr9(this, (byte) 0));
            addView(g, nqh.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) rh4.n(1, arrayList2);
            removeView(view);
            this.O.remove(view);
            this.P.remove(view);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                v67 v67Var = ((mr9) arrayList.get(i2)).e;
                if (v67Var != null && v67Var.n) {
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
        int i = aje.re;
        wie wieVar = this.n;
        this.r.setColor(aje.u0(i, wieVar));
        this.s.setColor(aje.u0(aje.fg, wieVar));
        jn9 jn9Var = this.w;
        if (jn9Var != null) {
            jn9Var.a();
        }
    }
}
