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
public abstract class huc extends View {
    public static final Object s0 = new Object();
    public float E;
    public boolean F;
    public boolean G;
    public String H;
    public long I;
    public a5c J;
    public final Paint K;
    public final b5c L;
    public final qac M;
    public final hsc N;
    public boolean O;
    public ParcelFileDescriptor P;
    public MediaMetadataRetriever Q;
    public guc R;
    public final ArrayList S;
    public euc T;
    public long U;
    public int V;
    public int W;
    public long a;
    public int a0;
    public int b;
    public float b0;
    public int c;
    public float c0;
    public float d;
    public final RectF d0;
    public float e;
    public int e0;
    public float f;
    public int f0;
    public final Paint g0;
    public boolean h;
    public final ArrayList h0;
    public final Rect i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final Paint m0;
    public boolean n;
    public final Paint n0;
    public final Paint o0;
    public final gn p0;
    private Path q0;
    public boolean r;
    public boolean r0;
    public float s;
    public float w;
    public float x;
    public float y;

    public huc(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.K = new Paint(3);
        this.L = new b5c(this, new ztb(this, (byte) 20));
        this.M = new qac(this);
        this.N = new hsc(this, (byte) 8);
        this.S = new ArrayList();
        this.b0 = 1.0f;
        this.c0 = 0.0f;
        this.d0 = new RectF();
        this.f0 = 0;
        this.g0 = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.h0 = arrayList;
        Rect rect = new Rect();
        this.i0 = rect;
        Paint paint = new Paint(1);
        this.j0 = paint;
        Paint paint2 = new Paint(1);
        this.k0 = paint2;
        Paint paint3 = new Paint(1);
        this.l0 = paint3;
        Paint paint4 = new Paint(1);
        this.m0 = paint4;
        Paint paint5 = new Paint(1);
        this.n0 = paint5;
        Paint paint6 = new Paint(1);
        this.o0 = paint6;
        this.p0 = new gn(0.0f, this, 0L, 200L, a73.j);
        this.q0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    private a5c getDetailFrames() {
        String str;
        int i;
        int i2;
        a5c a5cVar = this.J;
        if (a5cVar == null && (str = this.H) != null && (i = this.V) > 0 && (i2 = this.W) > 0) {
            a5c a5cVar2 = new a5c(this, str, this.I, i, i2, false);
            this.J = a5cVar2;
            return a5cVar2;
        }
        return a5cVar;
    }

    public static float j() {
        return bm.O(12.0f) + bm.M(10.0f);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        bm.r(this.N);
        b5c b5cVar = this.L;
        int i = 0;
        b5cVar.d = false;
        if (b5cVar.j) {
            b5cVar.j = false;
            b5cVar.a.removeCallbacks(b5cVar.r);
        }
        b5cVar.c.f(true, 0.0f);
        this.M.b();
        a5c a5cVar = this.J;
        if (a5cVar != null) {
            a5cVar.g();
            this.J = null;
        }
        synchronized (s0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.P;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.P = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.Q;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.Q = null;
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        while (true) {
            int size = this.S.size();
            arrayList = this.S;
            if (i >= size) {
                break;
            }
            fuc fucVar = (fuc) arrayList.get(i);
            if (fucVar != null && (bitmap = fucVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        euc eucVar = this.T;
        if (eucVar != null) {
            eucVar.cancel(true);
            this.T = null;
        }
    }

    public final boolean b(float f) {
        float j;
        boolean z;
        float f2 = f - this.w;
        b5c b5cVar = this.L;
        if (b5cVar.d) {
            float j2 = j();
            f2 = Utilities.i(f2, k() + j2, j2);
        }
        float k = k();
        if (k <= 0.0f) {
            j = 0.0f;
        } else {
            j = (((f2 - j()) / k) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
        }
        boolean z2 = false;
        if (this.r) {
            float i = Utilities.i(j, this.e, this.d);
            this.s = i;
            if (i != j) {
                z2 = true;
            }
            this.F = z2;
            guc gucVar = this.R;
            if (gucVar != null) {
                ((a01) gucVar).e(i);
            }
            invalidate();
            return true;
        } else if (this.h) {
            float i2 = Utilities.i(j, this.e, 0.0f);
            this.d = i2;
            float f3 = this.e - i2;
            float f4 = this.b0;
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
            this.F = z;
            float f6 = this.s;
            if (f5 > f6) {
                this.s = f5;
            } else {
                float f7 = this.e;
                if (f7 < f6) {
                    this.s = f7;
                }
            }
            guc gucVar2 = this.R;
            if (gucVar2 != null) {
                a01 a01Var = (a01) gucVar2;
                PhotoViewer photoViewer = (PhotoViewer) a01Var.d;
                ctc ctcVar = photoViewer.G2;
                if (ctcVar != null) {
                    if (ctcVar.c0()) {
                        photoViewer.H2 = false;
                        photoViewer.G2.f0();
                        photoViewer.f0.invalidate();
                    }
                    a01Var.h(1);
                    a01Var.g(f5);
                    photoViewer.q3.h(false, 0.0f);
                    photoViewer.Z7.setProgress(f5);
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
            float f9 = this.b0;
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
            this.F = z2;
            float f11 = this.d;
            float f12 = this.s;
            if (f11 > f12) {
                this.s = f11;
            } else if (f10 < f12) {
                this.s = f10;
            }
            guc gucVar3 = this.R;
            if (gucVar3 != null) {
                ((a01) gucVar3).f(f10);
            }
            invalidate();
            return true;
        }
    }

    public abstract void c(Canvas canvas, RectF rectF);

    public final void d(float f, float f2, Canvas canvas, Paint paint) {
        float M = bm.M(2.0f);
        float M2 = bm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.l0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float h = h(f);
        RectF rectF = this.d0;
        rectF.set(h - bm.O(1.5f), f4, bm.O(1.5f) + h, f5);
        rectF.inset(-bm.O(0.66f), -bm.O(0.66f));
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint2);
        rectF.set(h - bm.O(1.5f), f4, bm.O(1.5f) + h, f5);
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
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
        if (this.F) {
            boolean z = this.h;
            b5c b5cVar = this.L;
            if (z) {
                b5cVar.b(this.d);
            } else if (this.n) {
                b5cVar.b(this.e);
            } else if (this.r) {
                b5cVar.b(this.s);
            }
        }
    }

    public final float g() {
        long j = this.a;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        float f = this.c0;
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
        b5c b5cVar = this.L;
        return xr1.j(b5cVar.f, b5cVar.c.c, b5cVar.a() * f, k, j);
    }

    public final void i(int i) {
        float f;
        int i2;
        if (this.Q == null) {
            return;
        }
        if (i == 0) {
            this.W = bm.M(38.0f);
            int i3 = this.b;
            if (i3 != 0 && (i2 = this.c) != 0) {
                f = i3 / i2;
            } else {
                f = 1.0f;
            }
            this.a0 = Math.max(1, (int) Math.ceil((getMeasuredWidth() - bm.M(32.0f)) / (this.W * Utilities.i(f, 1.3333334f, 0.5625f))));
            this.V = (int) Math.ceil((getMeasuredWidth() - bm.M(32.0f)) / this.a0);
            this.U = this.a / this.a0;
        }
        euc eucVar = new euc(this);
        this.T = eucVar;
        eucVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final float k() {
        return getMeasuredWidth() - (j() * 2.0f);
    }

    public final int l(float f) {
        boolean z;
        boolean z2;
        float h = h(this.d);
        float h2 = h(this.e);
        float M = bm.M(16.0f);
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
        b5c b5cVar = this.L;
        boolean z = b5cVar.d;
        qac qacVar = this.M;
        if (!z && !this.G) {
            qacVar.b();
            return;
        }
        if (this.h) {
            f = this.d;
            h = h(f) - bm.O(5.0f);
        } else if (this.n) {
            f = this.e;
            h = h(f) + bm.O(5.0f);
        } else if (this.r) {
            f = this.s;
            h = h(f);
        } else {
            qacVar.b();
            return;
        }
        float f2 = h;
        if (b5cVar.d && !this.r) {
            j = (this.e - this.d) * ((float) this.a);
        } else {
            j = -1;
        }
        this.M.i(f2, bm.M(2.0f), f * ((float) this.a), j);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.huc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.i0.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.e0 != size) {
            a5c a5cVar = this.J;
            if (a5cVar != null) {
                a5cVar.g();
                this.J = null;
            }
            int i3 = 0;
            while (true) {
                arrayList = this.S;
                if (i3 >= arrayList.size()) {
                    break;
                }
                fuc fucVar = (fuc) arrayList.get(i3);
                if (fucVar != null && (bitmap = fucVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            euc eucVar = this.T;
            if (eucVar != null) {
                eucVar.cancel(true);
                this.T = null;
            }
            invalidate();
            this.e0 = size;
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
            hsc hscVar = this.N;
            qac qacVar = this.M;
            b5c b5cVar = this.L;
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (this.Q != null) {
                    b5cVar.d = false;
                    if (b5cVar.j) {
                        b5cVar.j = false;
                        b5cVar.a.removeCallbacks(b5cVar.r);
                    }
                    b5cVar.c.f(true, 0.0f);
                    float h = h(this.d);
                    float h2 = h(this.s);
                    float h3 = h(this.e);
                    int M = bm.M(16.0f);
                    int M2 = bm.M(8.0f);
                    if (y >= 0.0f && y <= getMeasuredHeight()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (h3 != h) {
                        float f2 = M2;
                        if (h2 - f2 <= x && x <= f2 + h2 && z) {
                            guc gucVar = this.R;
                            if (gucVar != null) {
                                ((a01) gucVar).b(2);
                            }
                            this.r = true;
                            this.w = x - h2;
                            this.y = x;
                            this.x = x;
                            this.E = this.s;
                            qacVar.c();
                            this.G = false;
                            bm.r(hscVar);
                            if (this.r || l(x) != -1) {
                                bm.h3(hscVar, ViewConfiguration.getLongPressTimeout());
                            }
                            invalidate();
                            return true;
                        }
                    }
                    float f3 = M;
                    if (h - f3 <= x && x <= Math.min(h + f3, h3) && z) {
                        guc gucVar2 = this.R;
                        if (gucVar2 != null) {
                            ((a01) gucVar2).b(0);
                        }
                        this.h = true;
                        this.w = x - h;
                    } else if (h3 - f3 <= x && x <= f3 + h3 && z) {
                        guc gucVar3 = this.R;
                        if (gucVar3 != null) {
                            ((a01) gucVar3).b(1);
                        }
                        this.n = true;
                        this.w = x - h3;
                    } else if (h <= x && x <= h3 && z) {
                        guc gucVar4 = this.R;
                        if (gucVar4 != null) {
                            ((a01) gucVar4).b(2);
                        }
                        this.r = true;
                        float k = k();
                        if (k <= 0.0f) {
                            j = 0.0f;
                        } else {
                            j = (((x - j()) / k) - (b5cVar.f * b5cVar.c.c)) / b5cVar.a();
                        }
                        this.s = j;
                        guc gucVar5 = this.R;
                        if (gucVar5 != null) {
                            ((a01) gucVar5).e(j);
                        }
                        this.w = 0.0f;
                    }
                    this.y = x;
                    this.x = x;
                    this.E = this.s;
                    qacVar.c();
                    this.G = false;
                    bm.r(hscVar);
                    if (this.r) {
                    }
                    bm.h3(hscVar, ViewConfiguration.getLongPressTimeout());
                    invalidate();
                    return true;
                }
            } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    if (x != this.y) {
                        z2 = true;
                    }
                    this.y = x;
                    if (!b5cVar.d && Math.abs(x - this.x) > bm.e) {
                        bm.r(hscVar);
                        this.G = true;
                    }
                    if (b5cVar.d) {
                        b5cVar.f(x, j(), k());
                    }
                    if (b(x)) {
                        f();
                        b5cVar.d(e(), z2);
                        m();
                        return true;
                    }
                }
            } else {
                bm.r(hscVar);
                if (!b5cVar.d && this.G && ((this.h || this.n) && !pk7.e1().getBoolean("timelinePrecisionTipShown", false))) {
                    b5c.c();
                    if (this.h) {
                        f = this.d;
                    } else {
                        f = this.e;
                    }
                    qacVar.j(h(f), bm.M(2.0f), wi6.M0(2131743613, null));
                }
                View view = b5cVar.a;
                if (b5cVar.d) {
                    b5cVar.d = false;
                    if (b5cVar.j) {
                        b5cVar.j = false;
                        view.removeCallbacks(b5cVar.r);
                    }
                    view.invalidate();
                }
                qacVar.b();
                this.G = false;
                if (this.h) {
                    guc gucVar6 = this.R;
                    if (gucVar6 != null) {
                        ((a01) gucVar6).c(0);
                    }
                    this.h = false;
                    return true;
                } else if (this.n) {
                    guc gucVar7 = this.R;
                    if (gucVar7 != null) {
                        ((a01) gucVar7).c(1);
                    }
                    this.n = false;
                    return true;
                } else if (this.r) {
                    guc gucVar8 = this.R;
                    if (gucVar8 != null) {
                        ((a01) gucVar8).c(2);
                    }
                    this.r = false;
                }
            }
            return true;
        }
        return false;
    }

    public void setDelegate(guc gucVar) {
        this.R = gucVar;
    }

    public void setMaxProgressDiff(float f) {
        this.b0 = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.c0 = f;
    }

    public void setMode(int i) {
        if (this.f0 == i) {
            return;
        }
        this.f0 = i;
        invalidate();
    }

    public void setProgress(float f) {
        float f2 = 0.0f;
        if (this.O && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        if (j != 0) {
            f2 = 240.0f / ((float) j);
        }
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.p0.f(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        guc gucVar = this.R;
        if (gucVar != null) {
            ((a01) gucVar).b(1);
        }
        guc gucVar2 = this.R;
        if (gucVar2 != null) {
            ((a01) gucVar2).f(this.e);
        }
        guc gucVar3 = this.R;
        if (gucVar3 != null) {
            ((a01) gucVar3).c(1);
        }
        invalidate();
    }

    public void setTimeHintContainer(ViewGroup viewGroup) {
        this.M.h(viewGroup);
    }
}
