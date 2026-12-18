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
public final class hz9 extends uu9 implements c6c, j4c, ev9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final ca5 M;
    public final c5g N;
    public final ArrayList O;
    public final HashMap P;
    public a7b Q;
    public dy9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final hn b0;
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
    public final f6c n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final dv9 w;
    public final ImageView x;
    public final ImageView y;

    public hz9(Context context, f6c f6cVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && hwa.f()) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new hn(this, 0L, 320L, i83.h);
        this.n0 = new ArrayList();
        this.o0 = m7c.b;
        this.p0 = new Path();
        this.n = f6cVar;
        setWillNotDraw(false);
        f(0, cm.M(6.0f), 0, cm.M(4.0f));
        dv9 dv9Var = new dv9(context, f6cVar, new kf8(this, (byte) 17));
        this.w = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            ca5 ca5Var = new ca5(new y95());
            this.M = ca5Var;
            ca5Var.k(cm.M(24.0f));
            this.N = new c5g((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231580);
        addView(g, zdf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new ez9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, zdf.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new ez9(this, (byte) 2));
        updateColors();
    }

    private a7b getSpoilerEffect() {
        a7b a7bVar = null;
        if (this.S) {
            a7b a7bVar2 = this.Q;
            if (a7bVar2 != null && a7bVar2.i) {
                this.Q = null;
            } else {
                a7bVar = a7bVar2;
            }
            if (a7bVar == null) {
                a7b e = a7b.e(this);
                this.Q = e;
                return e;
            }
        }
        return a7bVar;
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
            this.m0.setInterpolator(i83.h);
            this.m0.addUpdateListener(new v79(this, (byte) 14));
            this.m0.addListener(new fo(this, i3, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i32 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i32 - i2);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(i83.h);
        this.m0.addUpdateListener(new v79(this, (byte) 14));
        this.m0.addListener(new fo(this, i32, (byte) 9));
        this.m0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.fg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return cm.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        f6c f6cVar = this.n;
        int i = this.o0;
        int i2 = m7c.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = j6c.u0(j6c.X5, f6cVar);
                if (getBackground() instanceof qw9) {
                    ((qw9) getBackground()).a(u0);
                }
                int s = j6c.s(u0, j6c.u0(j6c.c6, f6cVar));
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
                pj4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.I.contains(view)) {
            mm0 mm0Var = this.a;
            if (mm0Var == null) {
                size = 0;
            } else {
                size = mm0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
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
            ca5 ca5Var = this.M;
            hn0 hn0Var = new hn0(ca5Var, ca5Var, ca5Var);
            hn0Var.q(this.N);
            hn0Var.s(cm.M(16.0f));
            this.P.put(imageView, hn0Var);
        } else {
            int i = j6c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f6c f6cVar = this.n;
            m7c.s(imageView, i, f6cVar, mode);
            int i2 = j6c.X5;
            w2a W = j6c.W(j6c.u0(i2, f6cVar), j6c.s(j6c.u0(i2, f6cVar), j6c.u0(j6c.c6, f6cVar)), 20, 20);
            this.n0.add(W);
            imageView.setBackground(new sw9(W));
        }
        nkf.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    @Override
    public yv9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public mm0 getRow() {
        return this.a;
    }

    public final void h(Canvas canvas, ImageView imageView) {
        hn0 hn0Var;
        if (imageView.getVisibility() != 0 || (hn0Var = (hn0) this.P.get(imageView)) == null) {
            return;
        }
        hn0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        hn0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        fn0 fn0Var = hn0Var.m0;
        if (fn0Var != null) {
            fn0Var.h = true;
        }
        hn0Var.draw(canvas);
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.w.e(arrayList);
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
        hz9 hz9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = hz9Var.getPaddingTop();
        int paddingLeft = hz9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (hz9Var.getWidth() - paddingLeft) - hz9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        mm0 mm0Var = hz9Var.a;
        if (mm0Var == null) {
            size = 0;
        } else {
            size = mm0Var.k.size();
        }
        if (size > 0) {
            hz9Var.p0.rewind();
            hz9Var.p0.addRoundRect(0.0f, paddingTop, max, hz9Var.T + paddingTop, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(hz9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, hz9Var.T + paddingTop);
        }
        boolean m = hz9Var.m();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList = hz9Var.H;
        if (m && arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        mm0 mm0Var2 = hz9Var.a;
        if (mm0Var2 == null) {
            size2 = 0;
        } else {
            size2 = mm0Var2.k.size();
        }
        if (size2 > 0) {
            i = cm.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = hz9Var.r;
        if (z && (((i7 = hz9Var.d0) == 0 && hz9Var.e0 < 0.0f) || (i7 == arrayList.size() - 1 && hz9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, hz9Var.T + paddingTop, paint);
        }
        int size3 = arrayList.size();
        ArrayList arrayList2 = hz9Var.K;
        if (size3 == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + hz9Var.T);
                kz9 kz9Var = (kz9) arrayList.get(0);
                ImageReceiver imageReceiver = kz9Var.b;
                if (kz9Var.b()) {
                    imageReceiver.j0(rectF2);
                    imageReceiver.setAlpha(kz9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList.size() && i10 < arrayList2.size()) {
            kz9 kz9Var2 = (kz9) arrayList.get(i10);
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
                kz9Var2.a.q0(i3, i4, i5, i6);
                kz9Var2.b.q0(i3, i4, i5, i6);
            } else {
                c = c2;
                kz9Var2.a.q0(i8, i8, i8, i8);
                kz9Var2.b.q0(i8, i8, i8, i8);
            }
            boolean c3 = kz9Var2.c();
            ImageReceiver imageReceiver2 = kz9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.h0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (kz9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = kz9Var2.d;
            nc7 nc7Var = kz9Var2.e;
            if (nc7Var != null && nc7Var.a()) {
                int M = cm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, kz9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = i9;
            }
            nc7 nc7Var2 = kz9Var2.e;
            if (nc7Var2 != null && nc7Var2.n && kz9Var2.c()) {
                a7b spoilerEffect = hz9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = kz9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (kz9Var2.b()) {
                    imageReceiver3.j0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, hz9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i10++;
            hz9Var = this;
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
            if (!o.isEmpty() && (o.size() != 1 || ((nc7) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((nc7) o.get(i)).a()) {
                    this.R.a.u2(this.a, (nc7) o.get(i));
                    return;
                }
                return;
            }
            dy9 dy9Var = this.R;
            mm0 mm0Var = this.a;
            ky9 ky9Var = dy9Var.a;
            ky9Var.n4 = mm0Var;
            ky9Var.t3.m(0);
        }
    }

    public final boolean m() {
        mm0 mm0Var = this.a;
        if (mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                kz9 kz9Var = (kz9) arrayList.get(i);
                kz9Var.a.H();
                kz9Var.b.H();
                kz9Var.a();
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
            kz9 kz9Var = (kz9) arrayList.get(i);
            kz9Var.a.J();
            kz9Var.b.J();
            kz9Var.c = null;
            i++;
        }
        a7b a7bVar = this.Q;
        if (a7bVar != null) {
            a7bVar.b(this);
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
        ca5 ca5Var;
        ImageView imageView;
        ImageView imageView2;
        k4c textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        k(canvas);
        hn hnVar = this.b0;
        float f3 = hnVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(cm.O(3.0f), 0.0f, cm.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = cm.M(5.0f) + ((getPaddingTop() + this.T) - cm.M(23.0f));
            int M4 = cm.M(4.0f) + le9.y(6.0f, size - 1, cm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = cm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (cm.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - cm.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - cm.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                q0.setAlpha((int) cyb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(cm.M(f2) + M2 + (cm.M(13.0f) * i), M3, (cm.M(1.0f) * max2) + cm.M(2.0f), q0);
            }
            canvas.restore();
        }
        dy9 dy9Var = this.R;
        if (dy9Var != null && (textSelectionHelper = dy9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (ca5Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !ca5Var.r) {
                    try {
                        k(ca5Var.h(width, height));
                    } finally {
                        ca5Var.i();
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
                        h(canvas, imageView3);
                    }
                    i2++;
                }
                h(canvas, imageView);
                h(canvas, imageView2);
            }
        }
        if (hnVar.i) {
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
        if (xjf.b(this.a) > 0) {
            i5 = cm.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.T);
        int M = cm.M(6.0f);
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
                if (i10 < o.size() && ((nc7) o.get(i10)).a != 0) {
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
                                int M2 = left - cm.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = fr1.v(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz9.onTouchEvent(android.view.MotionEvent):boolean");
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
            kz9 kz9Var = new kz9(this, this.n);
            if (this.S) {
                kz9Var.a.H();
                kz9Var.b.H();
                kz9Var.a();
            }
            arrayList.add(kz9Var);
        }
        while (arrayList.size() > o.size()) {
            kz9 kz9Var2 = (kz9) nk4.n(1, arrayList);
            kz9Var2.a.J();
            kz9Var2.b.J();
            kz9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            kz9 kz9Var3 = (kz9) arrayList.get(i);
            kz9Var3.e = (nc7) o.get(i);
            kz9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231583);
            g.setOnClickListener(new ez9(this, (byte) 0));
            addView(g, zdf.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) nk4.n(1, arrayList2);
            removeView(view);
            this.O.remove(view);
            this.P.remove(view);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nc7 nc7Var = ((kz9) arrayList.get(i2)).e;
                if (nc7Var != null && nc7Var.n) {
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
                i = 2131231584;
            } else {
                i = 2131231581;
            }
            if (i == this.c0) {
                return;
            }
            this.c0 = i;
            if (z) {
                cm.O3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = j6c.re;
        f6c f6cVar = this.n;
        this.r.setColor(j6c.u0(i, f6cVar));
        this.s.setColor(j6c.u0(j6c.fg, f6cVar));
        dv9 dv9Var = this.w;
        if (dv9Var != null) {
            dv9Var.a();
        }
    }
}
