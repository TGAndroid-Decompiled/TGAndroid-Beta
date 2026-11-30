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
public final class ul9 extends jh9 implements hqb, pob, th9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final o05 J;
    public final zj2 K;
    public final ArrayList L;
    public final HashMap M;
    public yra N;
    public qk9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final lm V;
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
    public final kqb n;
    public final Paint r;
    public final Paint s;
    public final sh9 w;
    public final ImageView x;
    public final ImageView y;

    public ul9(Context context, kqb kqbVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && kha.f()) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new lm(this, 0L, 320L, t43.h);
        this.k0 = new ArrayList();
        this.l0 = nrb.b;
        this.m0 = new Path();
        this.n = kqbVar;
        setWillNotDraw(false);
        f(0, gl.M(6.0f), 0, gl.M(4.0f));
        sh9 sh9Var = new sh9(context, kqbVar, new r29(this, (byte) 6));
        this.w = sh9Var;
        addView(sh9Var.a, que.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            o05 o05Var = new o05(new l05());
            this.J = o05Var;
            o05Var.l(gl.M(24.0f));
            this.K = new zj2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231578);
        addView(g, que.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new rl9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, que.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new rl9(this, (byte) 2));
        updateColors();
    }

    private yra getSpoilerEffect() {
        yra yraVar = null;
        if (this.P) {
            yra yraVar2 = this.N;
            if (yraVar2 != null && yraVar2.i) {
                this.N = null;
            } else {
                yraVar = yraVar2;
            }
            if (yraVar == null) {
                yra e = yra.e(this);
                this.N = e;
                return e;
            }
        }
        return yraVar;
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
            this.j0.setInterpolator(t43.h);
            this.j0.addUpdateListener(new k69(this, (byte) 2));
            this.j0.addListener(new cn(this, i3, (byte) 10));
            this.j0.start();
        }
        i = 1;
        int i32 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i32 - i2);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(t43.h);
        this.j0.addUpdateListener(new k69(this, (byte) 2));
        this.j0.addListener(new cn(this, i32, (byte) 10));
        this.j0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.xe));
        hashSet.add(Integer.valueOf(pqb.lg));
    }

    @Override
    public final void b() {
        this.w.i();
    }

    @Override
    public final int d() {
        return gl.M(16.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        kqb kqbVar = this.n;
        int i = this.l0;
        int i2 = nrb.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int v0 = pqb.v0(pqb.d6, kqbVar);
                if (getBackground() instanceof dj9) {
                    ((dj9) getBackground()).a(v0);
                }
                int v = pqb.v(v0, pqb.v0(pqb.i6, kqbVar));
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
                yc4.g(e, true);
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
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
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
            o05 o05Var = this.J;
            jl0 jl0Var = new jl0(o05Var, o05Var, o05Var);
            jl0Var.q(this.K);
            jl0Var.s(gl.M(16.0f));
            this.M.put(imageView, jl0Var);
        } else {
            int i = pqb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            kqb kqbVar = this.n;
            nrb.s(imageView, i, kqbVar, mode);
            int i2 = pqb.d6;
            hf0 Z = pqb.Z(pqb.v0(i2, kqbVar), pqb.v(pqb.v0(i2, kqbVar), pqb.v0(pqb.i6, kqbVar)), 20, 20);
            this.k0.add(Z);
            imageView.setBackground(new fj9(Z));
        }
        g1f.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override
    public mi9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public mk0 getRow() {
        return this.a;
    }

    public final void h(Canvas canvas, ImageView imageView) {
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
        ko5 ko5Var;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ul9 ul9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = ul9Var.getPaddingTop();
        int paddingLeft = ul9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (ul9Var.getWidth() - paddingLeft) - ul9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        mk0 mk0Var = ul9Var.a;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size > 0) {
            ul9Var.m0.rewind();
            ul9Var.m0.addRoundRect(0.0f, paddingTop, max, ul9Var.Q + paddingTop, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(ul9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, ul9Var.Q + paddingTop);
        }
        boolean n = ul9Var.n();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList2 = ul9Var.E;
        if (n && arrayList2.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        mk0 mk0Var2 = ul9Var.a;
        if (mk0Var2 == null) {
            size2 = 0;
        } else {
            size2 = mk0Var2.k.size();
        }
        if (size2 > 0) {
            i = gl.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = ul9Var.r;
        if (z && (((i7 = ul9Var.a0) == 0 && ul9Var.b0 < 0.0f) || (i7 == arrayList2.size() - 1 && ul9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, ul9Var.Q + paddingTop, paint);
        }
        int size3 = arrayList2.size();
        ko5 ko5Var2 = null;
        ArrayList arrayList3 = ul9Var.H;
        if (size3 == 1 && arrayList3.size() == 1) {
            RectF rectF = (RectF) arrayList3.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + ul9Var.Q);
                xl9 xl9Var = (xl9) arrayList2.get(0);
                ImageReceiver imageReceiver = xl9Var.b;
                if (xl9Var.b()) {
                    imageReceiver.k0(rectF2);
                    imageReceiver.setAlpha(xl9Var.a.i1);
                    imageReceiver.h(canvas2, null);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList2.size() && i10 < arrayList3.size()) {
            xl9 xl9Var2 = (xl9) arrayList2.get(i10);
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
                xl9Var2.a.r0(i3, i4, i5, i6);
                xl9Var2.b.r0(i3, i4, i5, i6);
            } else {
                c = c2;
                xl9Var2.a.r0(i8, i8, i8, i8);
                xl9Var2.b.r0(i8, i8, i8, i8);
            }
            boolean c3 = xl9Var2.c();
            ImageReceiver imageReceiver2 = xl9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.i0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (xl9Var2.c()) {
                imageReceiver2.h(canvas2, ko5Var2);
            }
            RadialProgress2 radialProgress2 = xl9Var2.d;
            t17 t17Var = xl9Var2.e;
            if (t17Var != null && t17Var.a()) {
                int M = gl.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.p(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.o(true, xl9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = 1;
            }
            t17 t17Var2 = xl9Var2.e;
            if (t17Var2 != null && t17Var2.n && xl9Var2.c()) {
                yra spoilerEffect = ul9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = xl9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (xl9Var2.b()) {
                    imageReceiver3.k0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    ko5Var = null;
                    imageReceiver3.h(canvas2, null);
                } else {
                    ko5Var = null;
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    arrayList = arrayList3;
                    spoilerEffect.c(canvas2, ul9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                } else {
                    arrayList = arrayList3;
                }
                canvas.restore();
            } else {
                arrayList = arrayList3;
                ko5Var = null;
            }
            i10++;
            ul9Var = this;
            canvas2 = canvas;
            arrayList3 = arrayList;
            i9 = i2;
            ko5Var2 = ko5Var;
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
            if (!o.isEmpty() && (o.size() != 1 || ((t17) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((t17) o.get(i)).a()) {
                    this.O.a.q2(this.a, (t17) o.get(i));
                    return;
                }
                return;
            }
            qk9 qk9Var = this.O;
            mk0 mk0Var = this.a;
            xk9 xk9Var = qk9Var.a;
            xk9Var.j4 = mk0Var;
            xk9Var.p3.d(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                xl9 xl9Var = (xl9) arrayList.get(i);
                xl9Var.a.I();
                xl9Var.b.I();
                xl9Var.a();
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
            xl9 xl9Var = (xl9) arrayList.get(i);
            xl9Var.a.K();
            xl9Var.b.K();
            xl9Var.c = null;
            i++;
        }
        yra yraVar = this.N;
        if (yraVar != null) {
            yraVar.b(this);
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
        o05 o05Var;
        ImageView imageView;
        ImageView imageView2;
        qob textSelectionHelper;
        float f;
        int M;
        float f2;
        float M2;
        int paddingTop = getPaddingTop();
        j(canvas);
        lm lmVar = this.V;
        float f3 = lmVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(gl.O(3.0f), 0.0f, gl.O(1.0f), Integer.MIN_VALUE);
            }
            int size = arrayList.size();
            float M3 = gl.M(5.0f) + ((getPaddingTop() + this.Q) - gl.M(23.0f));
            int M4 = gl.M(4.0f) + ck9.y(6.0f, size - 1, gl.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M4 < max) {
                M2 = ((max - M4) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                int M5 = gl.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                M2 = (gl.M(4.0f) + paddingLeft) - (Utilities.i(f4 - (((max - gl.M(8.0f)) / 2) / M5), Math.max(0, (size - (M << 1)) - 1), 0.0f) * M5);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - gl.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i = 0; i < size; i++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i - f4));
                n0.setAlpha((int) mqb.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(gl.M(f2) + M2 + (gl.M(13.0f) * i), M3, (gl.M(1.0f) * max2) + gl.M(2.0f), n0);
            }
            canvas.restore();
        }
        qk9 qk9Var = this.O;
        if (qk9Var != null && (textSelectionHelper = qk9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (o05Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !o05Var.r) {
                    try {
                        j(o05Var.i(width, height));
                    } finally {
                        o05Var.j();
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
        if (lmVar.i) {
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
        if (l0f.b(this.a) > 0) {
            i5 = gl.M(16.0f);
        } else {
            i5 = 0;
        }
        this.w.g(paddingLeft - i5, paddingRight - i5, i6, getPaddingTop() + this.Q);
        int M = gl.M(6.0f);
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
                if (i10 < o.size() && ((t17) o.get(i10)).a != 0) {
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
                                int M2 = left - gl.M(4.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul9.onTouchEvent(android.view.MotionEvent):boolean");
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
            xl9 xl9Var = new xl9(this, this.n);
            if (this.P) {
                xl9Var.a.I();
                xl9Var.b.I();
                xl9Var.a();
            }
            arrayList.add(xl9Var);
        }
        while (arrayList.size() > o.size()) {
            xl9 xl9Var2 = (xl9) me4.l(1, arrayList);
            xl9Var2.a.K();
            xl9Var2.b.K();
            xl9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            xl9 xl9Var3 = (xl9) arrayList.get(i);
            xl9Var3.e = (t17) o.get(i);
            xl9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231581);
            g.setOnClickListener(new rl9(this, (byte) 0));
            addView(g, que.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) me4.l(1, arrayList2);
            removeView(view);
            this.L.remove(view);
            this.M.remove(view);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                t17 t17Var = ((xl9) arrayList.get(i2)).e;
                if (t17Var != null && t17Var.n) {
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
                gl.M3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = pqb.xe;
        kqb kqbVar = this.n;
        this.r.setColor(pqb.v0(i, kqbVar));
        this.s.setColor(pqb.v0(pqb.lg, kqbVar));
        sh9 sh9Var = this.w;
        if (sh9Var != null) {
            sh9Var.a();
        }
    }
}
