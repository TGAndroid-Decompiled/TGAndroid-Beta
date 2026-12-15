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
public final class ds9 extends rn9 implements oxb, xvb, bo9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final k55 J;
    public final bm2 K;
    public final ArrayList L;
    public final HashMap M;
    public yya N;
    public zq9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final gn V;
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
    public final rxb n;
    public final Paint r;
    public final Paint s;
    public final ao9 w;
    public final ImageView x;
    public final ImageView y;

    public ds9(Context context, rxb rxbVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && doa.f()) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new gn(this, 0L, 320L, f73.h);
        this.k0 = new ArrayList();
        this.l0 = xyb.b;
        this.m0 = new Path();
        this.n = rxbVar;
        setWillNotDraw(false);
        f(0, bm.M(6.0f), 0, bm.M(4.0f));
        ao9 ao9Var = new ao9(context, rxbVar, new hx8(this, (byte) 10));
        this.w = ao9Var;
        addView(ao9Var.a, x2f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            k55 k55Var = new k55(new g55());
            this.J = k55Var;
            k55Var.k(bm.M(24.0f));
            this.K = new bm2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231578);
        addView(g, x2f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new as9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, x2f.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new as9(this, (byte) 2));
        updateColors();
    }

    private yya getSpoilerEffect() {
        yya yyaVar = null;
        if (this.P) {
            yya yyaVar2 = this.N;
            if (yyaVar2 != null && yyaVar2.i) {
                this.N = null;
            } else {
                yyaVar = yyaVar2;
            }
            if (yyaVar == null) {
                yya e = yya.e(this);
                this.N = e;
                return e;
            }
        }
        return yyaVar;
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
            this.j0.setInterpolator(f73.h);
            this.j0.addUpdateListener(new b29(this, (byte) 13));
            this.j0.addListener(new eo(this, i3, (byte) 9));
            this.j0.start();
        }
        i = 1;
        int i32 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i32 - i2);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(f73.h);
        this.j0.addUpdateListener(new b29(this, (byte) 13));
        this.j0.addListener(new eo(this, i32, (byte) 9));
        this.j0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.re));
        hashSet.add(Integer.valueOf(vxb.fg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return bm.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        rxb rxbVar = this.n;
        int i = this.l0;
        int i2 = xyb.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int u0 = vxb.u0(vxb.X5, rxbVar);
                if (getBackground() instanceof mp9) {
                    ((mp9) getBackground()).a(u0);
                }
                int s = vxb.s(u0, vxb.u0(vxb.c6, rxbVar));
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
                zf4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.F.contains(view)) {
            wl0 wl0Var = this.a;
            if (wl0Var == null) {
                size = 0;
            } else {
                size = wl0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.m0.rewind();
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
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
            k55 k55Var = this.J;
            rm0 rm0Var = new rm0(k55Var, k55Var, k55Var);
            rm0Var.q(this.K);
            rm0Var.s(bm.M(16.0f));
            this.M.put(imageView, rm0Var);
        } else {
            int i = vxb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            rxb rxbVar = this.n;
            xyb.s(imageView, i, rxbVar, mode);
            int i2 = vxb.X5;
            tv9 W = vxb.W(vxb.u0(i2, rxbVar), vxb.s(vxb.u0(i2, rxbVar), vxb.u0(vxb.c6, rxbVar)), 20, 20);
            this.k0.add(W);
            imageView.setBackground(new op9(W));
        }
        h9f.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override
    public vo9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public wl0 getRow() {
        return this.a;
    }

    public final void h(Canvas canvas, ImageView imageView) {
        rm0 rm0Var;
        if (imageView.getVisibility() != 0 || (rm0Var = (rm0) this.M.get(imageView)) == null) {
            return;
        }
        rm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        rm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        pm0 pm0Var = rm0Var.j0;
        if (pm0Var != null) {
            pm0Var.h = true;
        }
        rm0Var.draw(canvas);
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
        ArrayList arrayList;
        st5 st5Var;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ds9 ds9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = ds9Var.getPaddingTop();
        int paddingLeft = ds9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (ds9Var.getWidth() - paddingLeft) - ds9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        wl0 wl0Var = ds9Var.a;
        if (wl0Var == null) {
            size = 0;
        } else {
            size = wl0Var.k.size();
        }
        if (size > 0) {
            ds9Var.m0.rewind();
            ds9Var.m0.addRoundRect(0.0f, paddingTop, max, ds9Var.Q + paddingTop, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(ds9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, ds9Var.Q + paddingTop);
        }
        boolean n = ds9Var.n();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList2 = ds9Var.E;
        if (n && arrayList2.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        wl0 wl0Var2 = ds9Var.a;
        if (wl0Var2 == null) {
            size2 = 0;
        } else {
            size2 = wl0Var2.k.size();
        }
        if (size2 > 0) {
            i = bm.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = ds9Var.r;
        if (z && (((i7 = ds9Var.a0) == 0 && ds9Var.b0 < 0.0f) || (i7 == arrayList2.size() - 1 && ds9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, ds9Var.Q + paddingTop, paint);
        }
        int size3 = arrayList2.size();
        st5 st5Var2 = null;
        ArrayList arrayList3 = ds9Var.H;
        if (size3 == 1 && arrayList3.size() == 1) {
            RectF rectF = (RectF) arrayList3.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + ds9Var.Q);
                gs9 gs9Var = (gs9) arrayList2.get(0);
                ImageReceiver imageReceiver = gs9Var.b;
                if (gs9Var.b()) {
                    imageReceiver.k0(rectF2);
                    imageReceiver.setAlpha(gs9Var.a.i1);
                    imageReceiver.h(canvas2, null);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList2.size() && i10 < arrayList3.size()) {
            gs9 gs9Var2 = (gs9) arrayList2.get(i10);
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
                gs9Var2.a.r0(i3, i4, i5, i6);
                gs9Var2.b.r0(i3, i4, i5, i6);
            } else {
                c = c2;
                gs9Var2.a.r0(i8, i8, i8, i8);
                gs9Var2.b.r0(i8, i8, i8, i8);
            }
            boolean c3 = gs9Var2.c();
            ImageReceiver imageReceiver2 = gs9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.i0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (gs9Var2.c()) {
                imageReceiver2.h(canvas2, st5Var2);
            }
            RadialProgress2 radialProgress2 = gs9Var2.d;
            r67 r67Var = gs9Var2.e;
            if (r67Var != null && r67Var.a()) {
                int M = bm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, gs9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = 1;
            }
            r67 r67Var2 = gs9Var2.e;
            if (r67Var2 != null && r67Var2.n && gs9Var2.c()) {
                yya spoilerEffect = ds9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = gs9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (gs9Var2.b()) {
                    imageReceiver3.k0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    st5Var = null;
                    imageReceiver3.h(canvas2, null);
                } else {
                    st5Var = null;
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    arrayList = arrayList3;
                    spoilerEffect.c(canvas2, ds9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                } else {
                    arrayList = arrayList3;
                }
                canvas.restore();
            } else {
                arrayList = arrayList3;
                st5Var = null;
            }
            i10++;
            ds9Var = this;
            canvas2 = canvas;
            arrayList3 = arrayList;
            i9 = i2;
            st5Var2 = st5Var;
            c2 = c;
            i8 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.O != null && this.a != null) {
            List o = o();
            if (!o.isEmpty() && (o.size() != 1 || ((r67) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((r67) o.get(i)).a()) {
                    this.O.a.u2(this.a, (r67) o.get(i));
                    return;
                }
                return;
            }
            zq9 zq9Var = this.O;
            wl0 wl0Var = this.a;
            gr9 gr9Var = zq9Var.a;
            gr9Var.k4 = wl0Var;
            gr9Var.q3.i(0);
        }
    }

    public final boolean n() {
        wl0 wl0Var = this.a;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                gs9 gs9Var = (gs9) arrayList.get(i);
                gs9Var.a.I();
                gs9Var.b.I();
                gs9Var.a();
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
            gs9 gs9Var = (gs9) arrayList.get(i);
            gs9Var.a.K();
            gs9Var.b.K();
            gs9Var.c = null;
            i++;
        }
        yya yyaVar = this.N;
        if (yyaVar != null) {
            yyaVar.b(this);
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
        k55 k55Var;
        ImageView imageView;
        ImageView imageView2;
        yvb textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        k(canvas);
        gn gnVar = this.V;
        float f3 = gnVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(bm.O(3.0f), 0.0f, bm.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = bm.M(5.0f) + ((getPaddingTop() + this.Q) - bm.M(23.0f));
            int M4 = bm.M(4.0f) + ms9.x(6.0f, size - 1, bm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = bm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (bm.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - bm.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - bm.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                n0.setAlpha((int) c4c.f(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(bm.M(f2) + M2 + (bm.M(13.0f) * i), M3, (bm.M(1.0f) * max2) + bm.M(2.0f), n0);
            }
            canvas.restore();
        }
        zq9 zq9Var = this.O;
        if (zq9Var != null && (textSelectionHelper = zq9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T > textSelectionHelper.p0 && T <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (k55Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !k55Var.r) {
                    try {
                        k(k55Var.h(width, height));
                    } finally {
                        k55Var.i();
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
                        h(canvas, imageView3);
                    }
                    i2++;
                }
                h(canvas, imageView);
                h(canvas, imageView2);
            }
        }
        if (gnVar.i) {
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
        if (s8f.b(this.a) > 0) {
            i5 = bm.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.Q);
        int M = bm.M(6.0f);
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
                if (i10 < o.size() && ((r67) o.get(i10)).a != 0) {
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
                                int M2 = left - bm.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = ds1.w(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds9.onTouchEvent(android.view.MotionEvent):boolean");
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
            gs9 gs9Var = new gs9(this, this.n);
            if (this.P) {
                gs9Var.a.I();
                gs9Var.b.I();
                gs9Var.a();
            }
            arrayList.add(gs9Var);
        }
        while (arrayList.size() > o.size()) {
            gs9 gs9Var2 = (gs9) go4.l(1, arrayList);
            gs9Var2.a.K();
            gs9Var2.b.K();
            gs9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            gs9 gs9Var3 = (gs9) arrayList.get(i);
            gs9Var3.e = (r67) o.get(i);
            gs9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231581);
            g.setOnClickListener(new as9(this, (byte) 0));
            addView(g, x2f.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) go4.l(1, arrayList2);
            removeView(view);
            this.L.remove(view);
            this.M.remove(view);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                r67 r67Var = ((gs9) arrayList.get(i2)).e;
                if (r67Var != null && r67Var.n) {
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
                bm.O3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = vxb.re;
        rxb rxbVar = this.n;
        this.r.setColor(vxb.u0(i, rxbVar));
        this.s.setColor(vxb.u0(vxb.fg, rxbVar));
        ao9 ao9Var = this.w;
        if (ao9Var != null) {
            ao9Var.a();
        }
    }
}
