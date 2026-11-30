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
public final class bn9 extends qi9 implements qrb, xpb, aj9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final j15 J;
    public final ak2 K;
    public final ArrayList L;
    public final HashMap M;
    public gta N;
    public xl9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final mm V;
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
    public final trb n;
    public final Paint r;
    public final Paint s;
    public final zi9 w;
    public final ImageView x;
    public final ImageView y;

    public bn9(Context context, trb trbVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && qia.f()) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new mm(this, 0L, 320L, v43.h);
        this.k0 = new ArrayList();
        this.l0 = vsb.b;
        this.m0 = new Path();
        this.n = trbVar;
        setWillNotDraw(false);
        f(0, hl.M(6.0f), 0, hl.M(4.0f));
        zi9 zi9Var = new zi9(context, trbVar, new eb9(this, (byte) 4));
        this.w = zi9Var;
        addView(zi9Var.a, rwe.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            j15 j15Var = new j15(new g15());
            this.J = j15Var;
            j15Var.l(hl.M(24.0f));
            this.K = new ak2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231578);
        addView(g, rwe.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new ym9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, rwe.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new ym9(this, (byte) 2));
        updateColors();
    }

    private gta getSpoilerEffect() {
        gta gtaVar = null;
        if (this.P) {
            gta gtaVar2 = this.N;
            if (gtaVar2 != null && gtaVar2.i) {
                this.N = null;
            } else {
                gtaVar = gtaVar2;
            }
            if (gtaVar == null) {
                gta e = gta.e(this);
                this.N = e;
                return e;
            }
        }
        return gtaVar;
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
            this.j0.setInterpolator(v43.h);
            this.j0.addUpdateListener(new q79(this, (byte) 2));
            this.j0.addListener(new dn(this, i3, (byte) 10));
            this.j0.start();
        }
        i = 1;
        int i32 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i32 - i2);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(v43.h);
        this.j0.addUpdateListener(new q79(this, (byte) 2));
        this.j0.addListener(new dn(this, i32, (byte) 10));
        this.j0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.xe));
        hashSet.add(Integer.valueOf(xrb.lg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return hl.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        trb trbVar = this.n;
        int i = this.l0;
        int i2 = vsb.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int v0 = xrb.v0(xrb.d6, trbVar);
                if (getBackground() instanceof kk9) {
                    ((kk9) getBackground()).a(v0);
                }
                int v = xrb.v(v0, xrb.v0(xrb.i6, trbVar));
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
                ed4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int size;
        if (this.F.contains(view)) {
            mk0 mk0Var = this.a;
            if (mk0Var == null) {
                size = 0;
            } else {
                size = mk0Var.k.size();
            }
            if (size > 0) {
                canvas.save();
                this.m0.rewind();
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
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
            j15 j15Var = this.J;
            jl0 jl0Var = new jl0(j15Var, j15Var, j15Var);
            jl0Var.q(this.K);
            jl0Var.s(hl.M(16.0f));
            this.M.put(imageView, jl0Var);
        } else {
            int i = xrb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            trb trbVar = this.n;
            vsb.s(imageView, i, trbVar, mode);
            int i2 = xrb.d6;
            hf0 Z = xrb.Z(xrb.v0(i2, trbVar), xrb.v(xrb.v0(i2, trbVar), xrb.v0(xrb.i6, trbVar)), 20, 20);
            this.k0.add(Z);
            imageView.setBackground(new mk9(Z));
        }
        c3f.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override
    public tj9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public mk0 getRow() {
        return this.a;
    }

    public final void i(Canvas canvas, ImageView imageView) {
        jl0 jl0Var;
        if (imageView.getVisibility() != 0 || (jl0Var = (jl0) this.M.get(imageView)) == null) {
            return;
        }
        jl0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        jl0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        hl0 hl0Var = jl0Var.h0;
        if (hl0Var != null) {
            hl0Var.h = true;
        }
        jl0Var.draw(canvas);
    }

    public final void j(Canvas canvas) {
        int size;
        boolean z;
        int size2;
        int i;
        char c;
        int i2;
        ArrayList arrayList;
        op5 op5Var;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        bn9 bn9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = bn9Var.getPaddingTop();
        int paddingLeft = bn9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (bn9Var.getWidth() - paddingLeft) - bn9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        mk0 mk0Var = bn9Var.a;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size > 0) {
            bn9Var.m0.rewind();
            bn9Var.m0.addRoundRect(0.0f, paddingTop, max, bn9Var.Q + paddingTop, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(bn9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, bn9Var.Q + paddingTop);
        }
        boolean n = bn9Var.n();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList2 = bn9Var.E;
        if (n && arrayList2.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        mk0 mk0Var2 = bn9Var.a;
        if (mk0Var2 == null) {
            size2 = 0;
        } else {
            size2 = mk0Var2.k.size();
        }
        if (size2 > 0) {
            i = hl.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = bn9Var.r;
        if (z && (((i7 = bn9Var.a0) == 0 && bn9Var.b0 < 0.0f) || (i7 == arrayList2.size() - 1 && bn9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, bn9Var.Q + paddingTop, paint);
        }
        int size3 = arrayList2.size();
        op5 op5Var2 = null;
        ArrayList arrayList3 = bn9Var.H;
        if (size3 == 1 && arrayList3.size() == 1) {
            RectF rectF = (RectF) arrayList3.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = hl.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + bn9Var.Q);
                en9 en9Var = (en9) arrayList2.get(0);
                ImageReceiver imageReceiver = en9Var.b;
                if (en9Var.b()) {
                    imageReceiver.k0(rectF2);
                    imageReceiver.setAlpha(en9Var.a.i1);
                    imageReceiver.h(canvas2, null);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList2.size() && i10 < arrayList3.size()) {
            en9 en9Var2 = (en9) arrayList2.get(i10);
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
                en9Var2.a.r0(i3, i4, i5, i6);
                en9Var2.b.r0(i3, i4, i5, i6);
            } else {
                c = c2;
                en9Var2.a.r0(i8, i8, i8, i8);
                en9Var2.b.r0(i8, i8, i8, i8);
            }
            boolean c3 = en9Var2.c();
            ImageReceiver imageReceiver2 = en9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.i0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (en9Var2.c()) {
                imageReceiver2.h(canvas2, op5Var2);
            }
            RadialProgress2 radialProgress2 = en9Var2.d;
            v27 v27Var = en9Var2.e;
            if (v27Var != null && v27Var.a()) {
                int M = hl.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.p(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.o(true, en9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = 1;
            }
            v27 v27Var2 = en9Var2.e;
            if (v27Var2 != null && v27Var2.n && en9Var2.c()) {
                gta spoilerEffect = bn9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = en9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (en9Var2.b()) {
                    imageReceiver3.k0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    op5Var = null;
                    imageReceiver3.h(canvas2, null);
                } else {
                    op5Var = null;
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    arrayList = arrayList3;
                    spoilerEffect.c(canvas2, bn9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                } else {
                    arrayList = arrayList3;
                }
                canvas.restore();
            } else {
                arrayList = arrayList3;
                op5Var = null;
            }
            i10++;
            bn9Var = this;
            canvas2 = canvas;
            arrayList3 = arrayList;
            i9 = i2;
            op5Var2 = op5Var;
            c2 = c;
            i8 = 0;
        }
        canvas.restore();
    }

    @Override
    public final void k(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void m(int i) {
        if (this.O != null && this.a != null) {
            List o = o();
            if (!o.isEmpty() && (o.size() != 1 || ((v27) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((v27) o.get(i)).a()) {
                    this.O.a.q2(this.a, (v27) o.get(i));
                    return;
                }
                return;
            }
            xl9 xl9Var = this.O;
            mk0 mk0Var = this.a;
            em9 em9Var = xl9Var.a;
            em9Var.j4 = mk0Var;
            em9Var.p3.f(0);
        }
    }

    public final boolean n() {
        mk0 mk0Var = this.a;
        if (mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                en9 en9Var = (en9) arrayList.get(i);
                en9Var.a.I();
                en9Var.b.I();
                en9Var.a();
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
            en9 en9Var = (en9) arrayList.get(i);
            en9Var.a.K();
            en9Var.b.K();
            en9Var.c = null;
            i++;
        }
        gta gtaVar = this.N;
        if (gtaVar != null) {
            gtaVar.b(this);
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
        j15 j15Var;
        ImageView imageView;
        ImageView imageView2;
        ypb textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        j(canvas);
        mm mmVar = this.V;
        float f3 = mmVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(hl.O(3.0f), 0.0f, hl.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = hl.M(5.0f) + ((getPaddingTop() + this.Q) - hl.M(23.0f));
            int M4 = hl.M(4.0f) + jl9.y(6.0f, size - 1, hl.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = hl.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (hl.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - hl.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - hl.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                n0.setAlpha((int) irb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(hl.M(f2) + M2 + (hl.M(13.0f) * i), M3, (hl.M(1.0f) * max2) + hl.M(2.0f), n0);
            }
            canvas.restore();
        }
        xl9 xl9Var = this.O;
        if (xl9Var != null && (textSelectionHelper = xl9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (j15Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !j15Var.r) {
                    try {
                        j(j15Var.i(width, height));
                    } finally {
                        j15Var.j();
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
        if (mmVar.i) {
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
        if (j2f.b(this.a) > 0) {
            i5 = hl.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.Q);
        int M = hl.M(6.0f);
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
                if (i10 < o.size() && ((v27) o.get(i10)).a != 0) {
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
                                int M2 = left - hl.M(4.0f);
                                if (imageView3.getMeasuredWidth() + i12 > M2) {
                                    f = dp1.x(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn9.onTouchEvent(android.view.MotionEvent):boolean");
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
            en9 en9Var = new en9(this, this.n);
            if (this.P) {
                en9Var.a.I();
                en9Var.b.I();
                en9Var.a();
            }
            arrayList.add(en9Var);
        }
        while (arrayList.size() > o.size()) {
            en9 en9Var2 = (en9) se4.m(1, arrayList);
            en9Var2.a.K();
            en9Var2.b.K();
            en9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            en9 en9Var3 = (en9) arrayList.get(i);
            en9Var3.e = (v27) o.get(i);
            en9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231581);
            g.setOnClickListener(new ym9(this, (byte) 0));
            addView(g, rwe.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) se4.m(1, arrayList2);
            removeView(view);
            this.L.remove(view);
            this.M.remove(view);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                v27 v27Var = ((en9) arrayList.get(i2)).e;
                if (v27Var != null && v27Var.n) {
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
                hl.M3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = xrb.xe;
        trb trbVar = this.n;
        this.r.setColor(xrb.v0(i, trbVar));
        this.s.setColor(xrb.v0(xrb.lg, trbVar));
        zi9 zi9Var = this.w;
        if (zi9Var != null) {
            zi9Var.a();
        }
    }
}
