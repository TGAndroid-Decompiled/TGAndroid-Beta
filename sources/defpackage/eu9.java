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
public final class eu9 extends sp9 implements h0c, pyb, cq9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final y55 J;
    public final bm2 K;
    public final ArrayList L;
    public final HashMap M;
    public c1b N;
    public at9 O;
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
    public final k0c n;
    public final Paint r;
    public final Paint s;
    public final bq9 w;
    public final ImageView x;
    public final ImageView y;

    public eu9(Context context, k0c k0cVar) {
        super(context);
        boolean z;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && hqa.f()) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new gn(this, 0L, 320L, a73.h);
        this.k0 = new ArrayList();
        this.l0 = r1c.b;
        this.m0 = new Path();
        this.n = k0cVar;
        setWillNotDraw(false);
        f(0, bm.M(6.0f), 0, bm.M(4.0f));
        bq9 bq9Var = new bq9(context, k0cVar, new wh8(this, (byte) 11));
        this.w = bq9Var;
        addView(bq9Var.a, o6f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            y55 y55Var = new y55(new u55());
            this.J = y55Var;
            y55Var.m(bm.M(24.0f));
            this.K = new bm2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(2131231580);
        addView(g, o6f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new bu9(this, (byte) 1));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, o6f.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new bu9(this, (byte) 2));
        updateColors();
    }

    private c1b getSpoilerEffect() {
        c1b c1bVar = null;
        if (this.P) {
            c1b c1bVar2 = this.N;
            if (c1bVar2 != null && c1bVar2.i) {
                this.N = null;
            } else {
                c1bVar = c1bVar2;
            }
            if (c1bVar == null) {
                c1b e = c1b.e(this);
                this.N = e;
                return e;
            }
        }
        return c1bVar;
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
            this.j0.setInterpolator(a73.h);
            this.j0.addUpdateListener(new s39(this, (byte) 13));
            this.j0.addListener(new eo(this, i3, (byte) 9));
            this.j0.start();
        }
        i = 1;
        int i32 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i32 - i2);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(a73.h);
        this.j0.addUpdateListener(new s39(this, (byte) 13));
        this.j0.addListener(new eo(this, i32, (byte) 9));
        this.j0.start();
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.fg));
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
        k0c k0cVar = this.n;
        int i = this.l0;
        int i2 = r1c.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int u0 = p0c.u0(p0c.X5, k0cVar);
                if (getBackground() instanceof pr9) {
                    ((pr9) getBackground()).a(u0);
                }
                int s = p0c.s(u0, p0c.u0(p0c.c6, k0cVar));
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
            vl0 vl0Var = this.a;
            if (vl0Var == null) {
                size = 0;
            } else {
                size = vl0Var.k.size();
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
            y55 y55Var = this.J;
            qm0 qm0Var = new qm0(y55Var, y55Var, y55Var);
            qm0Var.q(this.K);
            qm0Var.s(bm.M(16.0f));
            this.M.put(imageView, qm0Var);
        } else {
            int i = p0c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            k0c k0cVar = this.n;
            r1c.s(imageView, i, k0cVar, mode);
            int i2 = p0c.X5;
            tx9 X = p0c.X(p0c.u0(i2, k0cVar), p0c.s(p0c.u0(i2, k0cVar), p0c.u0(p0c.c6, k0cVar)), 20, 20);
            this.k0.add(X);
            imageView.setBackground(new rr9(X));
        }
        cdf.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override
    public wq9 getCaptionEditText() {
        return this.w.a;
    }

    @Override
    public vl0 getRow() {
        return this.a;
    }

    public final void i(Canvas canvas, ImageView imageView) {
        qm0 qm0Var;
        if (imageView.getVisibility() != 0 || (qm0Var = (qm0) this.M.get(imageView)) == null) {
            return;
        }
        qm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        qm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        om0 om0Var = qm0Var.h0;
        if (om0Var != null) {
            om0Var.h = true;
        }
        qm0Var.draw(canvas);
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
        eu9 eu9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = eu9Var.getPaddingTop();
        int paddingLeft = eu9Var.getPaddingLeft();
        int i8 = 0;
        int max = Math.max(0, (eu9Var.getWidth() - paddingLeft) - eu9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        vl0 vl0Var = eu9Var.a;
        if (vl0Var == null) {
            size = 0;
        } else {
            size = vl0Var.k.size();
        }
        if (size > 0) {
            eu9Var.m0.rewind();
            eu9Var.m0.addRoundRect(0.0f, paddingTop, max, eu9Var.Q + paddingTop, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(eu9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, eu9Var.Q + paddingTop);
        }
        boolean n = eu9Var.n();
        char c2 = 2;
        int i9 = 1;
        ArrayList arrayList = eu9Var.E;
        if (n && arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        vl0 vl0Var2 = eu9Var.a;
        if (vl0Var2 == null) {
            size2 = 0;
        } else {
            size2 = vl0Var2.k.size();
        }
        if (size2 > 0) {
            i = bm.M(8.0f);
        } else {
            i = 0;
        }
        Paint paint = eu9Var.r;
        if (z && (((i7 = eu9Var.a0) == 0 && eu9Var.b0 < 0.0f) || (i7 == arrayList.size() - 1 && eu9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, eu9Var.Q + paddingTop, paint);
        }
        int size3 = arrayList.size();
        ArrayList arrayList2 = eu9Var.H;
        if (size3 == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + eu9Var.Q);
                hu9 hu9Var = (hu9) arrayList.get(0);
                ImageReceiver imageReceiver = hu9Var.b;
                if (hu9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(hu9Var.a.i1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i10 = 0;
        while (i10 < arrayList.size() && i10 < arrayList2.size()) {
            hu9 hu9Var2 = (hu9) arrayList.get(i10);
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
                hu9Var2.a.p0(i3, i4, i5, i6);
                hu9Var2.b.p0(i3, i4, i5, i6);
            } else {
                c = c2;
                hu9Var2.a.p0(i8, i8, i8, i8);
                hu9Var2.b.p0(i8, i8, i8, i8);
            }
            boolean c3 = hu9Var2.c();
            ImageReceiver imageReceiver2 = hu9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (hu9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = hu9Var2.d;
            a87 a87Var = hu9Var2.e;
            if (a87Var != null && a87Var.a()) {
                int M = bm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i11 = M / 2;
                radialProgress2.o(round - i11, round2 - i11, round + i11, round2 + i11);
                i2 = 1;
                radialProgress2.n(true, hu9Var2.e.f);
                radialProgress2.draw(canvas2);
            } else {
                i2 = i9;
            }
            a87 a87Var2 = hu9Var2.e;
            if (a87Var2 != null && a87Var2.n && hu9Var2.c()) {
                c1b spoilerEffect = eu9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = hu9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (hu9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, eu9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                }
                canvas.restore();
            }
            i10++;
            eu9Var = this;
            canvas2 = canvas;
            i9 = i2;
            c2 = c;
            i8 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.O != null && this.a != null) {
            List o = o();
            if (!o.isEmpty() && (o.size() != 1 || ((a87) o.get(0)).a != 0)) {
                if (i >= 0 && i < o.size() && ((a87) o.get(i)).a()) {
                    this.O.a.v2(this.a, (a87) o.get(i));
                    return;
                }
                return;
            }
            at9 at9Var = this.O;
            vl0 vl0Var = this.a;
            ht9 ht9Var = at9Var.a;
            ht9Var.j4 = vl0Var;
            ht9Var.p3.i(0);
        }
    }

    public final boolean n() {
        vl0 vl0Var = this.a;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockSlideshow)) {
            return true;
        }
        return false;
    }

    public final java.util.List o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu9.o():java.util.List");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                hu9 hu9Var = (hu9) arrayList.get(i);
                hu9Var.a.H();
                hu9Var.b.H();
                hu9Var.a();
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
            hu9 hu9Var = (hu9) arrayList.get(i);
            hu9Var.a.J();
            hu9Var.b.J();
            hu9Var.c = null;
            i++;
        }
        c1b c1bVar = this.N;
        if (c1bVar != null) {
            c1bVar.b(this);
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
        y55 y55Var;
        ImageView imageView;
        ImageView imageView2;
        qyb textSelectionHelper;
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
            int M4 = bm.M(4.0f) + nu9.y(6.0f, size - 1, bm.M(7.0f) * size);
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
                n0.setAlpha((int) m0c.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(bm.M(f2) + M2 + (bm.M(13.0f) * i), M3, (bm.M(1.0f) * max2) + bm.M(2.0f), n0);
            }
            canvas.restore();
        }
        at9 at9Var = this.O;
        if (at9Var != null && (textSelectionHelper = at9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (y55Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !y55Var.r) {
                    try {
                        k(y55Var.j(width, height));
                    } finally {
                        y55Var.k();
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
        if (mcf.b(this.a) > 0) {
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
                if (i10 < o.size() && ((a87) o.get(i10)).a != 0) {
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
                                    f = xr1.w(measuredWidth - M2, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu9.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu9.onTouchEvent(android.view.MotionEvent):boolean");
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
            hu9 hu9Var = new hu9(this, this.n);
            if (this.P) {
                hu9Var.a.H();
                hu9Var.b.H();
                hu9Var.a();
            }
            arrayList.add(hu9Var);
        }
        while (arrayList.size() > o.size()) {
            hu9 hu9Var2 = (hu9) ho4.l(1, arrayList);
            hu9Var2.a.J();
            hu9Var2.b.J();
            hu9Var2.c = null;
        }
        for (int i = 0; i < o.size(); i++) {
            hu9 hu9Var3 = (hu9) arrayList.get(i);
            hu9Var3.e = (a87) o.get(i);
            hu9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(2131231583);
            g.setOnClickListener(new bu9(this, (byte) 0));
            addView(g, o6f.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            View view = (ImageView) ho4.l(1, arrayList2);
            removeView(view);
            this.L.remove(view);
            this.M.remove(view);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                a87 a87Var = ((hu9) arrayList.get(i2)).e;
                if (a87Var != null && a87Var.n) {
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
                i = 2131231584;
            } else {
                i = 2131231581;
            }
            if (i == this.W) {
                return;
            }
            this.W = i;
            if (z) {
                bm.P3(imageView, i);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override
    public final void updateColors() {
        int i = p0c.re;
        k0c k0cVar = this.n;
        this.r.setColor(p0c.u0(i, k0cVar));
        this.s.setColor(p0c.u0(p0c.fg, k0cVar));
        bq9 bq9Var = this.w;
        if (bq9Var != null) {
            bq9Var.a();
        }
    }
}
