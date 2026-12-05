package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class fz0 extends View {
    public float E;
    public float F;
    public long G;
    public boolean H;
    public boolean I;
    public VelocityTracker J;
    public float K;
    public boolean L;
    public float M;
    public Bitmap N;
    public BitmapShader O;
    public Paint P;
    public Matrix Q;
    public final RectF R;
    public final ArrayList S;
    public View T;
    public ValueAnimator U;
    public boolean V;
    public float W;
    public xy0 a;
    public ValueAnimator a0;
    public cz0 b;
    public final int[] b0;
    public uy0 c;
    public final int[] c0;
    public ValueAnimator d;
    public final RectF d0;
    public float e;
    public final RectF e0;
    public final um f;
    public final RectF f0;
    private final Path g0;
    public final OverScroller h;
    public asb h0;
    public boolean i0;
    public fg0 j0;
    public oo3 k0;
    public final int n;
    public final int r;
    public int s;
    public final bz0 w;
    public ez0 x;
    public boolean y;

    public fz0(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new um(this, 0L, 350L, j63.h);
        this.R = new RectF();
        this.S = new ArrayList();
        this.b0 = new int[2];
        this.c0 = new int[2];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        bz0 bz0Var = new bz0(this, this);
        this.w = bz0Var;
        zoc.l(this, bz0Var);
        setImportantForAccessibility(2);
        roc.i(this, new bh0(this, (byte) 16));
    }

    public static void g(ViewGroup viewGroup, float f, final y0 y0Var) {
        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            final SurfaceTexture d = ok.d();
            d.setDefaultBufferSize(viewGroup.getWidth(), viewGroup.getHeight());
            final Surface surface = new Surface(d);
            final Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
            lockHardwareCanvas.translate(0.0f, f);
            viewGroup.draw(lockHardwareCanvas);
            surface.unlockCanvasAndPost(lockHardwareCanvas);
            PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                @Override
                public final void onPixelCopyFinished(int i) {
                    y0 y0Var2 = y0.this;
                    Bitmap bitmap = createBitmap;
                    Surface surface2 = surface;
                    SurfaceTexture surfaceTexture = d;
                    if (i == 0) {
                        y0Var2.a(bitmap);
                    } else {
                        bitmap.recycle();
                        y0Var2.a(null);
                    }
                    surface2.release();
                    surfaceTexture.release();
                }
            }, new Handler());
            return;
        }
        y0Var.a(null);
    }

    private float getScrollStep() {
        return pl.M(200.0f);
    }

    private void setModalAccessibility(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        setImportantForAccessibility(i);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt != this) {
                    if (z) {
                        i2 = 4;
                    } else {
                        i2 = 0;
                    }
                    childAt.setImportantForAccessibility(i2);
                }
            }
        }
        bz0 bz0Var = this.w;
        if (bz0Var != null) {
            bz0Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.V == z) {
            return;
        }
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.V = z;
        xy0 xy0Var = this.a;
        if (xy0Var != null) {
            xy0Var.b = false;
            xy0Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        float f2 = this.W;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new yy0(this, (byte) 0));
        this.a0.addListener(new h0(this, (byte) 29));
        this.a0.setInterpolator(j63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    public final void b(cz0 cz0Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = cz0Var;
        cz0Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        wy0 c = cz0Var.c();
        xy0 xy0Var = this.a;
        ArrayList<wy0> tabs = xy0Var.getTabs();
        ArrayList<uy0> tabDrawables = xy0Var.getTabDrawables();
        uy0 uy0Var = new uy0(xy0Var, c);
        uy0Var.e.e(true, -1.0f);
        uy0Var.f.e(true, 0.0f);
        tabDrawables.add(uy0Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            uy0 uy0Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(uy0Var2.a);
            uy0Var2.d = indexOf;
            if (indexOf >= 0) {
                uy0Var2.c = indexOf;
            }
        }
        xy0Var.n();
        xy0Var.o(true);
        xy0Var.invalidate();
        vy0 vy0Var = xy0Var.e;
        if (vy0Var != null) {
            vy0Var.i();
        }
        this.c = uy0Var;
        post(new ts0(cz0Var, (byte) 8));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new yy0(this, (byte) 2));
        this.d.addListener(new j8(this, c, cz0Var, (byte) 2));
        pl.n(this.d, 220.0d, 30.0d);
        ValueAnimator valueAnimator3 = this.d;
        valueAnimator3.setDuration(((float) valueAnimator3.getDuration()) * 1.1f);
        this.d.start();
    }

    public final float c(boolean z) {
        return (e(z) - Math.min(3.0f, e(z))) - (Utilities.i(4.0f - e(z), 0.5f, 0.0f) * (Math.min(3.0f, e(z)) / 3.0f));
    }

    @Override
    public final void computeScroll() {
        OverScroller overScroller = this.h;
        if (overScroller.computeScrollOffset()) {
            setScrollOffset(overScroller.getCurrY() / getScrollStep());
            postInvalidateOnAnimation();
        }
    }

    public final float d(boolean z) {
        return Utilities.i(e(z), 1.0f, 0.0f) * ((-getScrollWindow()) / 3.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        float f;
        ArrayList arrayList;
        float f2;
        float scrollMin;
        fg0 i0;
        int i;
        float f3;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f4;
        float f5;
        float f6;
        float f7;
        int i5;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        cz0 cz0Var = this.b;
        float f8 = 1.0f;
        float f9 = 0.0f;
        int i6 = 1;
        int[] iArr = this.b0;
        int[] iArr2 = this.c0;
        int i7 = 0;
        RectF rectF2 = this.d0;
        if (cz0Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            dz0 mo10d = this.b.mo10d();
            float f10 = this.e;
            RectF rectF3 = this.f0;
            float y = mo10d.y(canvas2, rectF2, f10, rectF3, f10);
            if (this.c != null) {
                this.g0.rewind();
                this.g0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.g0);
                float B = wx6.B(1.0f, this.e, pl.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, B, rectF3.right, pl.M(50.0f) + B);
                this.a.setupTab(this.c);
                this.c.a(y, this.e, 1.0f, canvas, rectF2);
                canvas2 = canvas;
                rectF = rectF2;
                canvas2.restore();
            } else {
                canvas2 = canvas2;
                rectF = rectF2;
            }
            canvas2.restore();
        } else {
            rectF = rectF2;
        }
        if (this.W <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.T;
        RectF rectF4 = this.R;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.T.getWidth() + i5, this.T.getHeight() + (iArr[1] - iArr2[1]));
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        canvas2.clipRect(rectF4);
        canvas2.translate(rectF4.left, rectF4.top);
        float width = rectF4.width();
        float height = rectF4.height();
        float f11 = 255.0f;
        if (this.N != null) {
            this.Q.reset();
            float width2 = rectF4.width() / this.N.getWidth();
            this.Q.postScale(width2, width2);
            this.O.setLocalMatrix(this.Q);
            this.P.setAlpha((int) (this.W * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.P);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, 255, 31);
        float M = pl.M(55.0f) + pl.M(40.0f) + pl.m;
        float M2 = pl.M(68.0f);
        int min = (int) Math.min(pl.M(340.0f), 0.95f * width);
        if (pl.Q1()) {
            f = rectF4.height() * 0.5f;
        } else {
            f = 0.75f * height;
        }
        int i8 = (int) f;
        float f12 = width / 2.0f;
        float f13 = 0.0f;
        int i9 = 0;
        while (true) {
            arrayList = this.S;
            f2 = f11;
            if (i9 >= arrayList.size()) {
                break;
            }
            if (((ez0) arrayList.get(i9)).d.d >= 0) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            f13 += f7;
            i9++;
            f11 = f2;
        }
        float e = this.f.e(false, f13);
        if (getScrollWindow() <= 0.0f) {
            scrollMin = 0.0f;
        } else {
            scrollMin = ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f;
        }
        float T1 = pl.T1(0.0f, 1.0f - Utilities.i(scrollMin, 1.0f, 0.0f), this.W);
        int i10 = 0;
        while (true) {
            int i11 = i7;
            if (i10 >= arrayList.size() + 1) {
                break;
            }
            if (i10 == arrayList.size()) {
                f3 = M2;
                i3 = min;
                f4 = T1;
                i2 = i10;
                arrayList2 = arrayList;
                f6 = f8;
                i = i6;
                f5 = M;
            } else {
                ez0 ez0Var = (ez0) arrayList.get(i10);
                i = i6;
                if (i10 < arrayList.size()) {
                    uy0 uy0Var = ez0Var.d;
                }
                uy0 uy0Var2 = ez0Var.d;
                float f14 = f8;
                float[] fArr = ez0Var.h;
                float f15 = f9;
                float[] fArr2 = ez0Var.g;
                float f16 = M;
                Matrix matrix = ez0Var.f;
                float c = (e - f14) - uy0Var2.c();
                f3 = M2;
                i2 = i10;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * pl.M(6.0f)) + f16;
                float f17 = i8;
                float f18 = ((((height - f3) - (0.26f * f17)) - min2) * max) + min2;
                float f19 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.e0;
                rectF5.set(f12 - f19, f18, f12 + f19, f18 + f17);
                if ((rectF5.top > height || rectF5.bottom < f15 || T1 < 0.1f) && c < e - 3.0f) {
                    i4 = i;
                } else {
                    i4 = i11;
                }
                boolean z = i4;
                this.a.d(rectF, Utilities.i(uy0Var2.c(), f14, f15));
                rectF.offset(this.a.getX(), this.a.getY());
                pl.c2(T1, rectF, rectF5, rectF5);
                xy0 xy0Var = this.a;
                if (xy0Var != null) {
                    xy0Var.setupTab(uy0Var2);
                }
                if (rectF5.top <= height && rectF5.bottom >= 0.0f) {
                    canvas3.save();
                    ez0Var.a.set(rectF5);
                    matrix.reset();
                    fArr2[i11] = rectF5.left;
                    float f20 = rectF5.top;
                    fArr2[i] = f20;
                    float f21 = rectF5.right;
                    fArr2[2] = f21;
                    fArr2[3] = f20;
                    fArr2[4] = f21;
                    fArr2[5] = (rectF5.height() * 1.0f) + f20;
                    fArr2[6] = rectF5.left;
                    fArr2[7] = (rectF5.height() * 1.0f) + rectF5.top;
                    fArr[i11] = rectF5.left;
                    fArr[i] = rectF5.top - pl.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - pl.M(0.0f);
                    float f22 = T1 * 1.0f;
                    fArr[4] = (pl.T1(1.0f, 0.83f, f22) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (pl.T1(1.0f, 0.6f, f22) * ((rectF5.height() * 1.0f) + pl.M(0.0f))) + (rectF5.top - pl.M(0.0f));
                    fArr[6] = rectF5.centerX() - (pl.T1(1.0f, 0.83f, f22) * (rectF5.width() / 2.0f));
                    fArr[7] = (pl.T1(1.0f, 0.6f, f22) * ((rectF5.height() * 1.0f) + pl.M(0.0f))) + (rectF5.top - pl.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float T12 = pl.T1(uy0Var2.b(), 1.0f, this.W);
                    float T13 = pl.T1(Utilities.l((c - e) + 2.0f), 1.0f, Utilities.l((T1 - 0.1f) / 0.8f));
                    f6 = 1.0f;
                    f4 = T1;
                    f5 = f16;
                    Canvas canvas4 = canvas3;
                    ez0Var.b(canvas4, rectF5, z, T12, f22, T13);
                    canvas3 = canvas4;
                    canvas3.restore();
                } else {
                    f4 = T1;
                    f5 = f16;
                    f6 = 1.0f;
                }
            }
            i10 = i2 + 1;
            M = f5;
            T1 = f4;
            i6 = i;
            i7 = i11;
            f8 = f6;
            M2 = f3;
            min = i3;
            arrayList = arrayList2;
            f9 = 0.0f;
        }
        float f23 = M;
        int i12 = i6;
        canvas3.save();
        if (this.k0 == null) {
            this.k0 = new oo3((byte) 8);
        }
        RectF rectF6 = pl.P;
        rectF6.set(0.0f, 0.0f, width, f23);
        this.k0.r(canvas3, rectF6, i12, this.W);
        canvas3.restore();
        canvas3.restore();
        if (this.h0 == null) {
            this.h0 = new asb(ag6.M0(2131753084, null), 14.0f, pl.o());
        }
        if (this.j0 == null || this.i0 != lvb.I.o()) {
            boolean o = lvb.I.o();
            this.i0 = o;
            if (o) {
                i0 = lvb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.j0 = i0;
            } else {
                i0 = lvb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.j0 = i0;
            }
            i0.setCallback(this);
        }
        float M3 = this.h0.c + pl.M(24.0f);
        float f24 = (width - M3) / 2.0f;
        this.j0.setBounds((int) f24, (int) ((f23 - (pl.M(95.0f) / 2.0f)) - pl.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f23 - (pl.M(95.0f) / 2.0f)) + pl.M(14.0f)));
        this.j0.setAlpha((int) (this.W * f2));
        this.j0.draw(canvas3);
        this.h0.c(f24 + pl.M(12.0f), f23 - (pl.M(95.0f) / 2.0f), this.W, -1, canvas3);
        canvas.restore();
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        bz0 bz0Var;
        if (this.W > 0.0f && (bz0Var = this.w) != null && bz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz0.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float e(boolean z) {
        float f;
        float f2 = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                break;
            }
            if (((ez0) arrayList.get(i)).d.d >= 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            f2 += f;
            i++;
        }
        if (z) {
            return this.f.e(false, f2);
        }
        return f2;
    }

    public final void f() {
        float f;
        uy0 uy0Var;
        xy0 xy0Var = this.a;
        if (xy0Var != null && (xy0Var.getParent() instanceof View)) {
            HashSet hashSet = vx0.b1;
            if (!hashSet.isEmpty()) {
                Iterator it = new HashSet(hashSet).iterator();
                while (it.hasNext()) {
                    ((vx0) it.next()).m(true);
                }
                pl.f3(new ts0(this, (byte) 9), 100L);
                return;
            }
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.d = null;
            }
            View view = (View) this.a.getParent();
            this.T = view;
            int[] iArr = this.b0;
            if (view != null) {
                view.getLocationOnScreen(iArr);
            } else {
                iArr[1] = 0;
                iArr[0] = 0;
            }
            int[] iArr2 = this.c0;
            getLocationOnScreen(iArr2);
            int i = iArr[0] - iArr2[0];
            int i2 = iArr[1] - iArr2[1];
            this.R.set(i, iArr[1] - iArr2[1], this.T.getWidth() + i, this.T.getHeight() + i2);
            View view2 = this.T;
            pl.n0 = true;
            this.N = pl.j2(14.0f, 14, view2);
            pl.n0 = false;
            Paint paint = new Paint(1);
            this.P = paint;
            Bitmap bitmap = this.N;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.O = bitmapShader;
            paint.setShader(bitmapShader);
            ColorMatrix colorMatrix = new ColorMatrix();
            if (lvb.I.o()) {
                f = 0.08f;
            } else {
                f = 0.25f;
            }
            pl.i(colorMatrix, f);
            this.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            this.Q = new Matrix();
            ArrayList arrayList = this.S;
            arrayList.clear();
            ArrayList<wy0> tabs = this.a.getTabs();
            ArrayList<uy0> tabDrawables = this.a.getTabDrawables();
            for (int size = tabs.size() - 1; size >= 0; size--) {
                wy0 wy0Var = tabs.get(size);
                int i3 = 0;
                while (true) {
                    if (i3 < tabDrawables.size()) {
                        uy0Var = tabDrawables.get(i3);
                        if (uy0Var.a == wy0Var) {
                            break;
                        }
                        i3++;
                    } else {
                        uy0Var = null;
                        break;
                    }
                }
                if (uy0Var != null) {
                    arrayList.add(new ez0(this, wy0Var, uy0Var));
                }
            }
            this.f.e(true, arrayList.size());
            setScrollOffset(getScrollMax());
            a(true);
        }
    }

    public float getScrollMax() {
        return c(true);
    }

    public float getScrollMin() {
        return d(true);
    }

    public float getScrollOffset() {
        return this.M;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.U = ofFloat;
        ofFloat.addUpdateListener(new yy0(this, (byte) 1));
        this.U.setDuration(250L);
        this.U.setInterpolator(j63.h);
        this.U.start();
    }

    public void setScrollOffset(float f) {
        this.M = f;
    }

    public void setTabsView(xy0 xy0Var) {
        this.a = xy0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.j0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void setSlowerDismiss(boolean z) {
    }
}
