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
public abstract class kpf extends View {
    public static final Object v0 = new Object();
    public float H;
    public boolean I;
    public boolean J;
    public String K;
    public long L;
    public bze M;
    public final Paint N;
    public final dze O;
    public final o4f P;
    public final tof Q;
    public boolean R;
    public ParcelFileDescriptor S;
    public MediaMetadataRetriever T;
    public jpf U;
    public final ArrayList V;
    public hpf W;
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
    public final un s0;
    private Path t0;
    public boolean u0;
    public float w;
    public float x;
    public float y;

    public kpf(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.N = new Paint(3);
        this.O = new dze(this, new gpf(this, (byte) 0));
        this.P = new o4f(this);
        this.Q = new tof(this, (byte) 1);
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
        this.s0 = new un(0.0f, this, 0L, 200L, t43.j);
        this.t0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private bze getDetailFrames() {
        String str;
        int i;
        int i2;
        bze bzeVar = this.M;
        if (bzeVar == null && (str = this.K) != null && (i = this.b0) > 0 && (i2 = this.c0) > 0) {
            bze bzeVar2 = new bze(this, str, this.L, i, i2, false);
            this.M = bzeVar2;
            return bzeVar2;
        }
        return bzeVar;
    }

    public static float j() {
        return pm.O(12.0f) + pm.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        pm.r(this.Q);
        dze dzeVar = this.O;
        int i = 0;
        dzeVar.d = false;
        if (dzeVar.j) {
            dzeVar.j = false;
            dzeVar.a.removeCallbacks(dzeVar.r);
        }
        dzeVar.c.f(true, 0.0f);
        this.P.b();
        bze bzeVar = this.M;
        if (bzeVar != null) {
            bzeVar.g();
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
                qe4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.T;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.T = null;
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        while (true) {
            int size = this.V.size();
            arrayList = this.V;
            if (i >= size) {
                break;
            }
            ipf ipfVar = (ipf) arrayList.get(i);
            if (ipfVar != null && (bitmap = ipfVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        hpf hpfVar = this.W;
        if (hpfVar != null) {
            hpfVar.cancel(true);
            this.W = null;
        }
    }

    public final boolean b(float f) {
        float j;
        boolean z;
        float f2 = f - this.w;
        dze dzeVar = this.O;
        if (dzeVar.d) {
            float j2 = j();
            f2 = Utilities.i(f2, k() + j2, j2);
        }
        float k = k();
        if (k <= 0.0f) {
            j = 0.0f;
        } else {
            j = (((f2 - j()) / k) - (dzeVar.f * dzeVar.c.c)) / dzeVar.a();
        }
        boolean z2 = false;
        if (this.r) {
            float i = Utilities.i(j, this.e, this.d);
            this.s = i;
            if (i != j) {
                z2 = true;
            }
            this.I = z2;
            jpf jpfVar = this.U;
            if (jpfVar != null) {
                ((a01) jpfVar).m(i);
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
            jpf jpfVar2 = this.U;
            if (jpfVar2 != null) {
                a01 a01Var = (a01) jpfVar2;
                PhotoViewer photoViewer = (PhotoViewer) a01Var.e;
                bof bofVar = photoViewer.J2;
                if (bofVar != null) {
                    if (bofVar.c0()) {
                        photoViewer.K2 = false;
                        photoViewer.J2.f0();
                        photoViewer.i0.invalidate();
                    }
                    a01Var.s(1);
                    a01Var.q(f5);
                    photoViewer.t3.h(false, 0.0f);
                    photoViewer.g8.setProgress(f5);
                    photoViewer.R2();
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
            jpf jpfVar3 = this.U;
            if (jpfVar3 != null) {
                ((a01) jpfVar3).n(f10);
            }
            invalidate();
            return true;
        }
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = pm.M(2.0f);
        float M2 = pm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.o0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        RectF rectF = this.g0;
        rectF.set(h - pm.O(1.5f), f4, pm.O(1.5f) + h, f5);
        rectF.inset(-pm.O(0.66f), -pm.O(0.66f));
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint2);
        rectF.set(h - pm.O(1.5f), f4, pm.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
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
            dze dzeVar = this.O;
            if (z) {
                dzeVar.b(this.d);
            } else if (this.n) {
                dzeVar.b(this.e);
            } else if (this.r) {
                dzeVar.b(this.s);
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
        dze dzeVar = this.O;
        return vp1.g(dzeVar.f, dzeVar.c.c, dzeVar.a() * f, k, j);
    }

    public final void i(int i) {
        float f;
        int i2;
        if (this.T == null) {
            return;
        }
        if (i == 0) {
            this.c0 = pm.M(38.0f);
            int i3 = this.b;
            if (i3 != 0 && (i2 = this.c) != 0) {
                f = i3 / i2;
            } else {
                f = 1.0f;
            }
            this.d0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - pm.M(32.0f)) / (this.c0 * Utilities.i(f, 1.3333334f, 0.5625f))));
            this.b0 = (int) Math.ceil((getMeasuredWidth() - pm.M(32.0f)) / this.d0);
            this.a0 = this.a / this.d0;
        }
        hpf hpfVar = new hpf(this);
        this.W = hpfVar;
        hpfVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        boolean z;
        boolean z2;
        float h = h(this.d);
        float h2 = h(this.e);
        float M = pm.M(16.0f);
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
        dze dzeVar = this.O;
        boolean z = dzeVar.d;
        o4f o4fVar = this.P;
        if (!z && !this.J) {
            o4fVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - pm.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + pm.O(5.0f);
        } else if (this.r) {
            f = this.s;
            h = h(f);
        } else {
            o4fVar.b();
            return;
        }
        float f2 = h;
        if (dzeVar.d && !this.r) {
            j = (this.e - this.d) * ((float) this.a);
        } else {
            j = -1;
        }
        this.P.i(f2, pm.M(2.0f), f * ((float) this.a), j);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpf.onDraw(android.graphics.Canvas):void");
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
            bze bzeVar = this.M;
            if (bzeVar != null) {
                bzeVar.g();
                this.M = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.V;
                if (i3 >= arrayList.size()) {
                    break;
                }
                ipf ipfVar = (ipf) arrayList.get(i3);
                if (ipfVar != null && (bitmap = ipfVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            hpf hpfVar = this.W;
            if (hpfVar != null) {
                hpfVar.cancel(true);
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
            tof tofVar = this.Q;
            o4f o4fVar = this.P;
            dze dzeVar = this.O;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.T != null) {
                    dzeVar.d = false;
                    if (dzeVar.j) {
                        dzeVar.j = false;
                        dzeVar.a.removeCallbacks(dzeVar.r);
                    }
                    dzeVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = pm.M(16.0f);
                    int M2 = pm.M(8.0f);
                    if (y >= 0.0f && y <= getMeasuredHeight()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (h3 != h) {
                        float f2 = M2;
                        if (h2 - f2 <= x && x <= f2 + h2 && z) {
                            jpf jpfVar = this.U;
                            if (jpfVar != null) {
                                ((a01) jpfVar).c(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.H = this.s;
                            o4fVar.c();
                            this.J = false;
                            pm.r(tofVar);
                            if (this.r || l(x) != -1) {
                                pm.i3(tofVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f3 = M;
                    if (h - f3 <= x && x <= Math.min(h + f3, h3) && z) {
                        jpf jpfVar2 = this.U;
                        if (jpfVar2 != null) {
                            ((a01) jpfVar2).c(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f3 <= x && x <= f3 + h3 && z) {
                        jpf jpfVar3 = this.U;
                        if (jpfVar3 != null) {
                            ((a01) jpfVar3).c(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        jpf jpfVar4 = this.U;
                        if (jpfVar4 != null) {
                            ((a01) jpfVar4).c(2);
                        }
                        this.r = true;
                        float k = k();
                        if (k <= 0.0f) {
                            j = 0.0f;
                        } else {
                            j = (((x - j()) / k) - (dzeVar.f * dzeVar.c.c)) / dzeVar.a();
                        }
                        this.s = j;
                        jpf jpfVar5 = this.U;
                        if (jpfVar5 != null) {
                            ((a01) jpfVar5).m(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.H = this.s;
                    o4fVar.c();
                    this.J = false;
                    pm.r(tofVar);
                    if (this.r) {
                    }
                    pm.i3(tofVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    if (x != this.y) {
                        z2 = true;
                    }
                    this.y = x;
                    if (!dzeVar.d && Math.abs(x - this.x) > pm.e) {
                        pm.r(tofVar);
                        this.J = true;
                    }
                    if (dzeVar.d) {
                        dzeVar.f(x, j(), k());
                    }
                    if (b(x)) {
                        f();
                        dzeVar.d(e(), z2);
                        m();
                        return true;
                    }
                }
            } else {
                pm.r(tofVar);
                if (!dzeVar.d && this.J && ((this.h || this.n) && !gg7.g1().getBoolean("timelinePrecisionTipShown", false))) {
                    dze.c();
                    if (this.h) {
                        f = this.d;
                    } else {
                        f = this.e;
                    }
                    o4fVar.j(h(f), pm.M(2.0f), rf6.M0(2131743549, null));
                }
                View view = dzeVar.a;
                if (dzeVar.d) {
                    dzeVar.d = false;
                    if (dzeVar.j) {
                        dzeVar.j = false;
                        view.removeCallbacks(dzeVar.r);
                    }
                    view.invalidate();
                }
                o4fVar.b();
                this.J = false;
                if (this.h) {
                    jpf jpfVar6 = this.U;
                    if (jpfVar6 != null) {
                        ((a01) jpfVar6).d(0);
                    }
                    this.h = false;
                    return true;
                } else if (this.n) {
                    jpf jpfVar7 = this.U;
                    if (jpfVar7 != null) {
                        ((a01) jpfVar7).d(1);
                    }
                    this.n = false;
                    return true;
                } else if (this.r) {
                    jpf jpfVar8 = this.U;
                    if (jpfVar8 != null) {
                        ((a01) jpfVar8).d(2);
                    }
                    this.r = false;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(jpf jpfVar) {
        this.U = jpfVar;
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
        jpf jpfVar = this.U;
        if (jpfVar != null) {
            ((a01) jpfVar).c(1);
        }
        jpf jpfVar2 = this.U;
        if (jpfVar2 != null) {
            ((a01) jpfVar2).n(this.e);
        }
        jpf jpfVar3 = this.U;
        if (jpfVar3 != null) {
            ((a01) jpfVar3).d(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.P.h(viewGroup);
    }
}
