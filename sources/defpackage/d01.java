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
public final class d01 extends View {
    public float H;
    public float I;
    public long J;
    public boolean K;
    public boolean L;
    public VelocityTracker M;
    public float N;
    public boolean O;
    public float P;
    public Bitmap Q;
    public BitmapShader R;
    public Paint S;
    public Matrix T;
    public final RectF U;
    public final ArrayList V;
    public View W;
    public vz0 a;
    public ValueAnimator a0;
    public a01 b;
    public boolean b0;
    public sz0 c;
    public float c0;
    public ValueAnimator d;
    public ValueAnimator d0;
    public float e;
    public final int[] e0;
    public final hn f;
    public final int[] f0;
    public final RectF g0;
    public final OverScroller h;
    public final RectF h0;
    public final RectF i0;
    private final Path j0;
    public y2c k0;
    public boolean l0;
    public w2a m0;
    public final int n;
    public re3 n0;
    public final int r;
    public int s;
    public final zz0 w;
    public c01 x;
    public boolean y;

    public d01(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new hn(this, 0L, 350L, i83.h);
        this.U = new RectF();
        this.V = new ArrayList();
        this.e0 = new int[2];
        this.f0 = new int[2];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        zz0 zz0Var = new zz0(this, this);
        this.w = zz0Var;
        c2d.l(this, zz0Var);
        setImportantForAccessibility(2);
        u1d.i(this, new xh0(this, (byte) 16));
    }

    public static void g(ViewGroup viewGroup, float f, final x0 x0Var) {
        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            final SurfaceTexture d = bl.d();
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
                    x0 x0Var2 = x0.this;
                    Bitmap bitmap = createBitmap;
                    Surface surface2 = surface;
                    SurfaceTexture surfaceTexture = d;
                    if (i == 0) {
                        x0Var2.a(bitmap);
                    } else {
                        bitmap.recycle();
                        x0Var2.a(null);
                    }
                    surface2.release();
                    surfaceTexture.release();
                }
            }, new Handler());
            return;
        }
        x0Var.a(null);
    }

    private float getScrollStep() {
        return cm.M(200.0f);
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
        zz0 zz0Var = this.w;
        if (zz0Var != null) {
            zz0Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.b0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b0 = z;
        vz0 vz0Var = this.a;
        if (vz0Var != null) {
            vz0Var.b = false;
            vz0Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        float f2 = this.c0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new wz0(this, (byte) 0));
        this.d0.addListener(new g0(this, (byte) 29));
        this.d0.setInterpolator(i83.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    public final void b(a01 a01Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = a01Var;
        a01Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        uz0 c = a01Var.c();
        vz0 vz0Var = this.a;
        ArrayList<uz0> tabs = vz0Var.getTabs();
        ArrayList<sz0> tabDrawables = vz0Var.getTabDrawables();
        sz0 sz0Var = new sz0(vz0Var, c);
        sz0Var.e.e(true, -1.0f);
        sz0Var.f.e(true, 0.0f);
        tabDrawables.add(sz0Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            sz0 sz0Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(sz0Var2.a);
            sz0Var2.d = indexOf;
            if (indexOf >= 0) {
                sz0Var2.c = indexOf;
            }
        }
        vz0Var.n();
        vz0Var.o(true);
        vz0Var.invalidate();
        tz0 tz0Var = vz0Var.e;
        if (tz0Var != null) {
            tz0Var.i();
        }
        this.c = sz0Var;
        post(new rt0(a01Var, (byte) 8));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new wz0(this, (byte) 2));
        this.d.addListener(new k8(this, c, a01Var, (byte) 2));
        cm.n(this.d, 220.0d, 30.0d);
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
        w2a g0;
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
        a01 a01Var = this.b;
        float f8 = 1.0f;
        float f9 = 0.0f;
        int i6 = 1;
        int[] iArr = this.e0;
        int[] iArr2 = this.f0;
        int i7 = 0;
        RectF rectF2 = this.g0;
        if (a01Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            b01 mo22d = this.b.mo22d();
            float f10 = this.e;
            RectF rectF3 = this.i0;
            float y = mo22d.y(canvas2, rectF2, f10, rectF3, f10);
            if (this.c != null) {
                this.j0.rewind();
                this.j0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.j0);
                float e = le9.e(1.0f, this.e, cm.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, e, rectF3.right, cm.M(50.0f) + e);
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
        if (this.c0 <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.W;
        RectF rectF4 = this.U;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + i5, this.W.getHeight() + (iArr[1] - iArr2[1]));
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
        if (this.Q != null) {
            this.T.reset();
            float width2 = rectF4.width() / this.Q.getWidth();
            this.T.postScale(width2, width2);
            this.R.setLocalMatrix(this.T);
            this.S.setAlpha((int) (this.c0 * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.S);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, 255, 31);
        float M = cm.M(55.0f) + cm.M(40.0f) + cm.m;
        float M2 = cm.M(68.0f);
        int min = (int) Math.min(cm.M(340.0f), 0.95f * width);
        if (cm.R1()) {
            f = rectF4.height() * 0.5f;
        } else {
            f = 0.75f * height;
        }
        int i8 = (int) f;
        float f12 = width / 2.0f;
        float f13 = 0.0f;
        int i9 = 0;
        while (true) {
            arrayList = this.V;
            f2 = f11;
            if (i9 >= arrayList.size()) {
                break;
            }
            if (((c01) arrayList.get(i9)).d.d >= 0) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            f13 += f7;
            i9++;
            f11 = f2;
        }
        float e2 = this.f.e(false, f13);
        if (getScrollWindow() <= 0.0f) {
            scrollMin = 0.0f;
        } else {
            scrollMin = ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f;
        }
        float U1 = cm.U1(0.0f, 1.0f - Utilities.i(scrollMin, 1.0f, 0.0f), this.c0);
        int i10 = 0;
        while (true) {
            int i11 = i7;
            if (i10 >= arrayList.size() + 1) {
                break;
            }
            if (i10 == arrayList.size()) {
                f3 = M2;
                i3 = min;
                f4 = U1;
                i2 = i10;
                arrayList2 = arrayList;
                f6 = f8;
                i = i6;
                f5 = M;
            } else {
                c01 c01Var = (c01) arrayList.get(i10);
                i = i6;
                if (i10 < arrayList.size()) {
                    sz0 sz0Var = c01Var.d;
                }
                sz0 sz0Var2 = c01Var.d;
                float f14 = f8;
                float[] fArr = c01Var.h;
                float f15 = f9;
                float[] fArr2 = c01Var.g;
                float f16 = M;
                Matrix matrix = c01Var.f;
                float c = (e2 - f14) - sz0Var2.c();
                f3 = M2;
                i2 = i10;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * cm.M(6.0f)) + f16;
                float f17 = i8;
                float f18 = ((((height - f3) - (0.26f * f17)) - min2) * max) + min2;
                float f19 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.h0;
                rectF5.set(f12 - f19, f18, f12 + f19, f18 + f17);
                if ((rectF5.top > height || rectF5.bottom < f15 || U1 < 0.1f) && c < e2 - 3.0f) {
                    i4 = i;
                } else {
                    i4 = i11;
                }
                boolean z = i4;
                this.a.d(rectF, Utilities.i(sz0Var2.c(), f14, f15));
                rectF.offset(this.a.getX(), this.a.getY());
                cm.d2(U1, rectF, rectF5, rectF5);
                vz0 vz0Var = this.a;
                if (vz0Var != null) {
                    vz0Var.setupTab(sz0Var2);
                }
                if (rectF5.top <= height && rectF5.bottom >= 0.0f) {
                    canvas3.save();
                    c01Var.a.set(rectF5);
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
                    fArr[i] = rectF5.top - cm.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - cm.M(0.0f);
                    float f22 = U1 * 1.0f;
                    fArr[4] = (cm.U1(1.0f, 0.83f, f22) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (cm.U1(1.0f, 0.6f, f22) * ((rectF5.height() * 1.0f) + cm.M(0.0f))) + (rectF5.top - cm.M(0.0f));
                    fArr[6] = rectF5.centerX() - (cm.U1(1.0f, 0.83f, f22) * (rectF5.width() / 2.0f));
                    fArr[7] = (cm.U1(1.0f, 0.6f, f22) * ((rectF5.height() * 1.0f) + cm.M(0.0f))) + (rectF5.top - cm.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float U12 = cm.U1(sz0Var2.b(), 1.0f, this.c0);
                    float U13 = cm.U1(Utilities.l((c - e2) + 2.0f), 1.0f, Utilities.l((U1 - 0.1f) / 0.8f));
                    f6 = 1.0f;
                    f4 = U1;
                    f5 = f16;
                    Canvas canvas4 = canvas3;
                    c01Var.b(canvas4, rectF5, z, U12, f22, U13);
                    canvas3 = canvas4;
                    canvas3.restore();
                } else {
                    f4 = U1;
                    f5 = f16;
                    f6 = 1.0f;
                }
            }
            i10 = i2 + 1;
            M = f5;
            U1 = f4;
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
        if (this.n0 == null) {
            this.n0 = new re3((byte) 12);
        }
        RectF rectF6 = cm.P;
        rectF6.set(0.0f, 0.0f, width, f23);
        this.n0.n(canvas3, rectF6, i12, this.c0);
        canvas3.restore();
        canvas3.restore();
        if (this.k0 == null) {
            this.k0 = new y2c(on6.M0(2131753086, null), 14.0f, cm.o());
        }
        if (this.m0 == null || this.l0 != j6c.I.o()) {
            boolean o = j6c.I.o();
            this.l0 = o;
            if (o) {
                g0 = j6c.g0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.m0 = g0;
            } else {
                g0 = j6c.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.m0 = g0;
            }
            g0.setCallback(this);
        }
        float M3 = this.k0.c + cm.M(24.0f);
        float f24 = (width - M3) / 2.0f;
        this.m0.setBounds((int) f24, (int) ((f23 - (cm.M(95.0f) / 2.0f)) - cm.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f23 - (cm.M(95.0f) / 2.0f)) + cm.M(14.0f)));
        this.m0.setAlpha((int) (this.c0 * f2));
        this.m0.draw(canvas3);
        this.k0.c(f24 + cm.M(12.0f), f23 - (cm.M(95.0f) / 2.0f), this.c0, -1, canvas3);
        canvas.restore();
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        zz0 zz0Var;
        if (this.c0 > 0.0f && (zz0Var = this.w) != null && zz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float e(boolean z) {
        float f;
        float f2 = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                break;
            }
            if (((c01) arrayList.get(i)).d.d >= 0) {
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
        sz0 sz0Var;
        vz0 vz0Var = this.a;
        if (vz0Var != null && (vz0Var.getParent() instanceof View)) {
            HashSet hashSet = ty0.e1;
            if (!hashSet.isEmpty()) {
                Iterator it = new HashSet(hashSet).iterator();
                while (it.hasNext()) {
                    ((ty0) it.next()).m(true);
                }
                cm.g3(new rt0(this, (byte) 9), 100L);
                return;
            }
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.d = null;
            }
            View view = (View) this.a.getParent();
            this.W = view;
            int[] iArr = this.e0;
            if (view != null) {
                view.getLocationOnScreen(iArr);
            } else {
                iArr[1] = 0;
                iArr[0] = 0;
            }
            int[] iArr2 = this.f0;
            getLocationOnScreen(iArr2);
            int i = iArr[0] - iArr2[0];
            int i2 = iArr[1] - iArr2[1];
            this.U.set(i, iArr[1] - iArr2[1], this.W.getWidth() + i, this.W.getHeight() + i2);
            View view2 = this.W;
            cm.n0 = true;
            this.Q = cm.k2(14.0f, 14, view2);
            cm.n0 = false;
            Paint paint = new Paint(1);
            this.S = paint;
            Bitmap bitmap = this.Q;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.R = bitmapShader;
            paint.setShader(bitmapShader);
            ColorMatrix colorMatrix = new ColorMatrix();
            if (j6c.I.o()) {
                f = 0.08f;
            } else {
                f = 0.25f;
            }
            cm.i(colorMatrix, f);
            this.S.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            this.T = new Matrix();
            ArrayList arrayList = this.V;
            arrayList.clear();
            ArrayList<uz0> tabs = this.a.getTabs();
            ArrayList<sz0> tabDrawables = this.a.getTabDrawables();
            for (int size = tabs.size() - 1; size >= 0; size--) {
                uz0 uz0Var = tabs.get(size);
                int i3 = 0;
                while (true) {
                    if (i3 < tabDrawables.size()) {
                        sz0Var = tabDrawables.get(i3);
                        if (sz0Var.a == uz0Var) {
                            break;
                        }
                        i3++;
                    } else {
                        sz0Var = null;
                        break;
                    }
                }
                if (sz0Var != null) {
                    arrayList.add(new c01(this, uz0Var, sz0Var));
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
        return this.P;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new wz0(this, (byte) 1));
        this.a0.setDuration(250L);
        this.a0.setInterpolator(i83.h);
        this.a0.start();
    }

    public void setScrollOffset(float f) {
        this.P = f;
    }

    public void setTabsView(vz0 vz0Var) {
        this.a = vz0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.m0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void setSlowerDismiss(boolean z) {
    }
}
