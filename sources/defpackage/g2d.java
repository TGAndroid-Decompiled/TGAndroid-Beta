package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public abstract class g2d extends View {
    public static final Object v0 = new Object();
    public float H;
    public boolean I;
    public boolean J;
    public String K;
    public long L;
    public nbc M;
    public final Paint N;
    public final obc O;
    public final ehc P;
    public final ulc Q;
    public boolean R;
    public ParcelFileDescriptor S;
    public MediaMetadataRetriever T;
    public f2d U;
    public final ArrayList V;
    public d2d W;
    public long a;
    public long a0;
    public int b;
    public int b0;
    public int c;
    public int c0;
    public float d;
    public int d0;
    public float e;
    public float e0;
    public float f;
    public float f0;
    public final RectF g0;
    public boolean h;
    public int h0;
    public int i0;
    public final Paint j0;
    public final ArrayList k0;
    public final Rect l0;
    public final Paint m0;
    public boolean n;
    public final Paint n0;
    public final Paint o0;
    public final Paint p0;
    public final Paint q0;
    public boolean r;
    public final Paint r0;
    public float s;
    public final io s0;
    private Path t0;
    public boolean u0;
    public float w;
    public float x;
    public float y;

    public g2d(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.N = new Paint(3);
        this.O = new obc(this, new p0c(this, (byte) 24));
        this.P = new ehc(this);
        this.Q = new ulc(this, (byte) 25);
        this.V = new ArrayList();
        this.e0 = 1.0f;
        this.f0 = 0.0f;
        this.g0 = new RectF();
        this.i0 = 0;
        this.j0 = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.k0 = arrayList;
        Rect rect = new Rect();
        this.l0 = rect;
        Paint paint = new Paint(1);
        this.m0 = paint;
        Paint paint2 = new Paint(1);
        this.n0 = paint2;
        Paint paint3 = new Paint(1);
        this.o0 = paint3;
        Paint paint4 = new Paint(1);
        this.p0 = paint4;
        Paint paint5 = new Paint(1);
        this.q0 = paint5;
        Paint paint6 = new Paint(1);
        this.r0 = paint6;
        this.s0 = new io(0.0f, this, 0L, 200L, k93.j);
        this.t0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private nbc getDetailFrames() {
        String str;
        int i;
        int i2;
        nbc nbcVar = this.M;
        if (nbcVar == null && (str = this.K) != null && (i = this.b0) > 0 && (i2 = this.c0) > 0) {
            nbc nbcVar2 = new nbc(this, str, this.L, i, i2, false);
            this.M = nbcVar2;
            return nbcVar2;
        }
        return nbcVar;
    }

    public static float j() {
        return cn.O(12.0f) + cn.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        cn.r(this.Q);
        obc obcVar = this.O;
        int i = 0;
        obcVar.d = false;
        if (obcVar.j) {
            obcVar.j = false;
            obcVar.a.removeCallbacks(obcVar.r);
        }
        obcVar.c.f(true, 0.0f);
        this.P.b();
        nbc nbcVar = this.M;
        if (nbcVar != null) {
            nbcVar.g();
            this.M = null;
        }
        synchronized (v0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.S;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.S = null;
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.T;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.T = null;
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        while (true) {
            int size = this.V.size();
            arrayList = this.V;
            if (i >= size) {
                break;
            }
            e2d e2dVar = (e2d) arrayList.get(i);
            if (e2dVar != null && (bitmap = e2dVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        d2d d2dVar = this.W;
        if (d2dVar != null) {
            d2dVar.cancel(true);
            this.W = null;
        }
    }

    public final boolean b(float f) {
        float j;
        boolean z;
        float f2 = f - this.w;
        obc obcVar = this.O;
        if (obcVar.d) {
            float j2 = j();
            f2 = Utilities.i(f2, k() + j2, j2);
        }
        float k = k();
        if (k <= 0.0f) {
            j = 0.0f;
        } else {
            j = (((f2 - j()) / k) - (obcVar.f * obcVar.c.c)) / obcVar.a();
        }
        boolean z2 = false;
        if (this.r) {
            float i = Utilities.i(j, this.e, this.d);
            this.s = i;
            if (i != j) {
                z2 = true;
            }
            this.I = z2;
            f2d f2dVar = this.U;
            if (f2dVar != null) {
                ((r11) f2dVar).e(i);
            }
            invalidate();
            return true;
        } else if (this.h) {
            float i2 = Utilities.i(j, this.e, 0.0f);
            this.d = i2;
            float f3 = this.e - i2;
            float f4 = this.e0;
            if (f3 > f4) {
                this.e = i2 + f4;
            } else if (f3 < g()) {
                float g = this.e - g();
                this.d = g;
                if (g < 0.0f) {
                    this.d = 0.0f;
                }
            }
            float f5 = this.d;
            if (f5 != j) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            float f6 = this.s;
            if (f5 > f6) {
                this.s = f5;
            } else {
                float f7 = this.e;
                if (f7 < f6) {
                    this.s = f7;
                }
            }
            f2d f2dVar2 = this.U;
            if (f2dVar2 != null) {
                r11 r11Var = (r11) f2dVar2;
                PhotoViewer photoViewer = (PhotoViewer) r11Var.d;
                a1d a1dVar = photoViewer.J2;
                if (a1dVar != null) {
                    if (a1dVar.c0()) {
                        photoViewer.K2 = false;
                        photoViewer.J2.f0();
                        photoViewer.i0.invalidate();
                    }
                    r11Var.i(1);
                    r11Var.g(f5);
                    photoViewer.t3.h(false, 0.0f);
                    photoViewer.c8.setProgress(f5);
                    photoViewer.Q2();
                }
            }
            invalidate();
            return true;
        } else if (!this.n) {
            return false;
        } else {
            float i3 = Utilities.i(j, 1.0f, this.d);
            this.e = i3;
            float f8 = i3 - this.d;
            float f9 = this.e0;
            if (f8 > f9) {
                this.d = i3 - f9;
            } else if (f8 < g()) {
                float g2 = g() + this.d;
                this.e = g2;
                if (g2 > 1.0f) {
                    this.e = 1.0f;
                }
            }
            float f10 = this.e;
            if (f10 != j) {
                z2 = true;
            }
            this.I = z2;
            float f11 = this.d;
            float f12 = this.s;
            if (f11 > f12) {
                this.s = f11;
            } else if (f10 < f12) {
                this.s = f10;
            }
            f2d f2dVar3 = this.U;
            if (f2dVar3 != null) {
                ((r11) f2dVar3).f(f10);
            }
            invalidate();
            return true;
        }
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = cn.M(2.0f);
        float M2 = cn.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.o0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        RectF rectF = this.g0;
        rectF.set(h - cn.O(1.5f), f4, cn.O(1.5f) + h, f5);
        rectF.inset(-cn.O(0.66f), -cn.O(0.66f));
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint2);
        rectF.set(h - cn.O(1.5f), f4, cn.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
    }

    public final long e() {
        float f;
        if (this.h) {
            f = this.d;
        } else if (this.n) {
            f = this.e;
        } else {
            f = this.s;
        }
        return f * ((float) this.a);
    }

    public final void f() {
        if (this.I) {
            boolean z = this.h;
            obc obcVar = this.O;
            if (z) {
                obcVar.b(this.d);
            } else if (this.n) {
                obcVar.b(this.e);
            } else if (this.r) {
                obcVar.b(this.s);
            }
        }
    }

    public final float g() {
        long j = this.a;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        float f = this.f0;
        if (i > 0) {
            f = Math.max(f, 1000.0f / ((float) j));
        }
        return Math.min(f, 1.0f);
    }

    public float getLeftProgress() {
        return this.d;
    }

    public long getLength() {
        return Math.max(1L, this.a);
    }

    public float getProgress() {
        return this.s;
    }

    public float getRightProgress() {
        return this.e;
    }

    public final float h(float f) {
        float j = j();
        float k = k();
        obc obcVar = this.O;
        return bs1.g(obcVar.f, obcVar.c.c, obcVar.a() * f, k, j);
    }

    public final void i(int i) {
        float f;
        int i2;
        if (this.T == null) {
            return;
        }
        if (i == 0) {
            this.c0 = cn.M(38.0f);
            int i3 = this.b;
            if (i3 != 0 && (i2 = this.c) != 0) {
                f = i3 / i2;
            } else {
                f = 1.0f;
            }
            this.d0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - cn.M(32.0f)) / (this.c0 * Utilities.i(f, 1.3333334f, 0.5625f))));
            this.b0 = (int) Math.ceil((getMeasuredWidth() - cn.M(32.0f)) / this.d0);
            this.a0 = this.a / this.d0;
        }
        d2d d2dVar = new d2d(this);
        this.W = d2dVar;
        d2dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        boolean z;
        boolean z2;
        float h = h(this.d);
        float h2 = h(this.e);
        float M = cn.M(16.0f);
        if (h - M <= f && f <= Math.min(h + M, h2)) {
            z = true;
        } else {
            z = false;
        }
        if (h2 - M <= f && f <= M + h2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (!z2 || Math.abs(f - h) <= Math.abs(f - h2)) {
                return 0;
            }
            return 1;
        } else if (z2) {
            return 1;
        } else {
            return -1;
        }
    }

    public final void m() {
        float f;
        float h;
        long j;
        obc obcVar = this.O;
        boolean z = obcVar.d;
        ehc ehcVar = this.P;
        if (!z && !this.J) {
            ehcVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - cn.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + cn.O(5.0f);
        } else if (this.r) {
            f = this.s;
            h = h(f);
        } else {
            ehcVar.b();
            return;
        }
        float f2 = h;
        if (obcVar.d && !this.r) {
            j = (this.e - this.d) * ((float) this.a);
        } else {
            j = -1;
        }
        this.P.i(f2, cn.M(2.0f), f * ((float) this.a), j);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g2d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.l0.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.k0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.h0 != size) {
            nbc nbcVar = this.M;
            if (nbcVar != null) {
                nbcVar.g();
                this.M = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.V;
                if (i3 >= arrayList.size()) {
                    break;
                }
                e2d e2dVar = (e2d) arrayList.get(i3);
                if (e2dVar != null && (bitmap = e2dVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            d2d d2dVar = this.W;
            if (d2dVar != null) {
                d2dVar.cancel(true);
                this.W = null;
            }
            invalidate();
            this.h0 = size;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z;
        float j;
        boolean z2 = false;
        if (motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            ulc ulcVar = this.Q;
            ehc ehcVar = this.P;
            obc obcVar = this.O;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.T != null) {
                    obcVar.d = false;
                    if (obcVar.j) {
                        obcVar.j = false;
                        obcVar.a.removeCallbacks(obcVar.r);
                    }
                    obcVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = cn.M(16.0f);
                    int M2 = cn.M(8.0f);
                    if (y >= 0.0f && y <= getMeasuredHeight()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (h3 != h) {
                        float f2 = M2;
                        if (h2 - f2 <= x && x <= f2 + h2 && z) {
                            f2d f2dVar = this.U;
                            if (f2dVar != null) {
                                ((r11) f2dVar).b(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.H = this.s;
                            ehcVar.c();
                            this.J = false;
                            cn.r(ulcVar);
                            if (this.r || l(x) != -1) {
                                cn.h3(ulcVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f3 = M;
                    if (h - f3 <= x && x <= Math.min(h + f3, h3) && z) {
                        f2d f2dVar2 = this.U;
                        if (f2dVar2 != null) {
                            ((r11) f2dVar2).b(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f3 <= x && x <= f3 + h3 && z) {
                        f2d f2dVar3 = this.U;
                        if (f2dVar3 != null) {
                            ((r11) f2dVar3).b(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        f2d f2dVar4 = this.U;
                        if (f2dVar4 != null) {
                            ((r11) f2dVar4).b(2);
                        }
                        this.r = true;
                        float k = k();
                        if (k <= 0.0f) {
                            j = 0.0f;
                        } else {
                            j = (((x - j()) / k) - (obcVar.f * obcVar.c.c)) / obcVar.a();
                        }
                        this.s = j;
                        f2d f2dVar5 = this.U;
                        if (f2dVar5 != null) {
                            ((r11) f2dVar5).e(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.H = this.s;
                    ehcVar.c();
                    this.J = false;
                    cn.r(ulcVar);
                    if (this.r) {
                    }
                    cn.h3(ulcVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    if (x != this.y) {
                        z2 = true;
                    }
                    this.y = x;
                    if (!obcVar.d && Math.abs(x - this.x) > cn.e) {
                        cn.r(ulcVar);
                        this.J = true;
                    }
                    if (obcVar.d) {
                        obcVar.f(x, j(), k());
                    }
                    if (b(x)) {
                        f();
                        obcVar.d(e(), z2);
                        m();
                        return true;
                    }
                }
            } else {
                cn.r(ulcVar);
                if (!obcVar.d && this.J && ((this.h || this.n) && !cq7.g1().getBoolean("timelinePrecisionTipShown", false))) {
                    obc.c();
                    if (this.h) {
                        f = this.d;
                    } else {
                        f = this.e;
                    }
                    ehcVar.j(h(f), cn.M(2.0f), uo6.M0(2131743585, null));
                }
                View view = obcVar.a;
                if (obcVar.d) {
                    obcVar.d = false;
                    if (obcVar.j) {
                        obcVar.j = false;
                        view.removeCallbacks(obcVar.r);
                    }
                    view.invalidate();
                }
                ehcVar.b();
                this.J = false;
                if (this.h) {
                    f2d f2dVar6 = this.U;
                    if (f2dVar6 != null) {
                        ((r11) f2dVar6).c(0);
                    }
                    this.h = false;
                    return true;
                } else if (this.n) {
                    f2d f2dVar7 = this.U;
                    if (f2dVar7 != null) {
                        ((r11) f2dVar7).c(1);
                    }
                    this.n = false;
                    return true;
                } else if (this.r) {
                    f2d f2dVar8 = this.U;
                    if (f2dVar8 != null) {
                        ((r11) f2dVar8).c(2);
                    }
                    this.r = false;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(f2d f2dVar) {
        this.U = f2dVar;
    }

    public void setMaxProgressDiff(float f) {
        this.e0 = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.f0 = f;
    }

    public void setMode(int i) {
        if (this.i0 == i) {
            return;
        }
        this.i0 = i;
        invalidate();
    }

    public void setProgress(float f) {
        float f2 = 0.0f;
        if (this.R && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        if (j != 0) {
            f2 = 240.0f / ((float) j);
        }
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.s0.f(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        f2d f2dVar = this.U;
        if (f2dVar != null) {
            ((r11) f2dVar).b(1);
        }
        f2d f2dVar2 = this.U;
        if (f2dVar2 != null) {
            ((r11) f2dVar2).f(this.e);
        }
        f2d f2dVar3 = this.U;
        if (f2dVar3 != null) {
            ((r11) f2dVar3).c(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.P.h(viewGroup);
    }
}
