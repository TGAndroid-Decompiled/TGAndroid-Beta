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
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class h1d extends View {
    public static final Object j0 = new Object();
    public MediaMetadataRetriever H;
    public g1d I;
    public final ArrayList J;
    public e1d K;
    public long L;
    public int M;
    public int N;
    public int O;
    public float P;
    public float Q;
    public final RectF R;
    public int S;
    public int T;
    public final Paint U;
    public final ArrayList V;
    public final Rect W;
    public long a;
    public final Paint a0;
    public int b;
    public final Paint b0;
    public int c;
    public final Paint c0;
    public float d;
    public final Paint d0;
    public float e;
    public final Paint e0;
    public float f;
    public final Paint f0;
    public final hn g0;
    public boolean h;
    private Path h0;
    public boolean i0;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public boolean x;
    public ParcelFileDescriptor y;

    public h1d(Context context) {
        super(context);
        this.e = 1.0f;
        this.s = 0.5f;
        this.J = new ArrayList();
        this.P = 1.0f;
        this.Q = 0.0f;
        this.R = new RectF();
        this.T = 0;
        this.U = new Paint(3);
        ArrayList arrayList = new ArrayList();
        this.V = arrayList;
        Rect rect = new Rect();
        this.W = rect;
        Paint paint = new Paint(1);
        this.a0 = paint;
        Paint paint2 = new Paint(1);
        this.b0 = paint2;
        Paint paint3 = new Paint(1);
        this.c0 = paint3;
        Paint paint4 = new Paint(1);
        this.d0 = paint4;
        Paint paint5 = new Paint(1);
        this.e0 = paint5;
        Paint paint6 = new Paint(1);
        this.f0 = paint6;
        this.g0 = new hn(0.0f, this, 0L, 200L, i83.j);
        this.h0 = new Path();
        paint.setColor(-1);
        paint2.setColor(-256);
        paint3.setColor(637534208);
        paint4.setColor(1291845632);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint6.setColor(-16777216);
        arrayList.add(rect);
    }

    public final void a() {
        ArrayList arrayList;
        Bitmap bitmap;
        synchronized (j0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.y;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                    this.y = null;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.H;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.H = null;
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        int i = 0;
        while (true) {
            int size = this.J.size();
            arrayList = this.J;
            if (i >= size) {
                break;
            }
            f1d f1dVar = (f1d) arrayList.get(i);
            if (f1dVar != null && (bitmap = f1dVar.a) != null) {
                bitmap.recycle();
            }
            i++;
        }
        arrayList.clear();
        e1d e1dVar = this.K;
        if (e1dVar != null) {
            e1dVar.cancel(true);
            this.K = null;
        }
    }

    public abstract void b(Canvas canvas, RectF rectF);

    public final void c(float f, float f2, Canvas canvas, Paint paint) {
        float O = cm.O(12.0f);
        float M = cm.M(2.0f);
        float M2 = cm.M(46.0f) + M;
        float f3 = (1.0f - f2) * ((M2 - M) / 2.0f);
        float f4 = M + f3;
        float f5 = M2 - f3;
        Paint paint2 = this.c0;
        paint2.setAlpha((int) (38.0f * f2));
        paint.setAlpha((int) (f2 * 255.0f));
        float measuredWidth = (((getMeasuredWidth() - (O * 2.0f)) - cm.M(20.0f)) * f) + O + cm.M(10.0f);
        RectF rectF = this.R;
        rectF.set(measuredWidth - cm.O(1.5f), f4, cm.O(1.5f) + measuredWidth, f5);
        rectF.inset(-cm.O(0.66f), -cm.O(0.66f));
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint2);
        rectF.set(measuredWidth - cm.O(1.5f), f4, cm.O(1.5f) + measuredWidth, f5);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
    }

    public final void d(int i) {
        float f;
        int i2;
        if (this.H == null) {
            return;
        }
        if (i == 0) {
            this.N = cm.M(38.0f);
            int i3 = this.b;
            if (i3 != 0 && (i2 = this.c) != 0) {
                f = i3 / i2;
            } else {
                f = 1.0f;
            }
            this.O = Math.max(1, (int) Math.ceil((getMeasuredWidth() - cm.M(32.0f)) / (this.N * Utilities.i(f, 1.3333334f, 0.5625f))));
            this.M = (int) Math.ceil((getMeasuredWidth() - cm.M(32.0f)) / this.O);
            this.L = this.a / this.O;
        }
        e1d e1dVar = new e1d(this);
        this.K = e1dVar;
        e1dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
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

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        float f4;
        float f5;
        float f6;
        Canvas canvas2;
        float O = cm.O(12.0f);
        float measuredWidth = getMeasuredWidth() - (O * 2.0f);
        float M = cm.M(10.0f) + O + ((int) ((measuredWidth - cm.M(20.0f)) * this.d));
        float M2 = cm.M(10.0f) + O + ((int) ((measuredWidth - cm.M(20.0f)) * this.e));
        float M3 = cm.M(6.0f);
        float M4 = M3 + cm.M(38.0f);
        ArrayList arrayList = this.J;
        if (arrayList.isEmpty() && this.K == null) {
            RectF rectF = cm.P;
            rectF.set(O, M3, measuredWidth + O, M4);
            canvas.save();
            this.h0.rewind();
            this.h0.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.h0);
            b(canvas, rectF);
            canvas.restore();
            d(0);
            f = 2.0f;
            f2 = 10.0f;
            f3 = 6.0f;
            f4 = M;
            f6 = M3;
            f5 = M2;
        } else {
            canvas.save();
            this.h0.rewind();
            RectF rectF2 = cm.P;
            float f7 = O + measuredWidth;
            rectF2.set(O, M3, f7, M4);
            f = 2.0f;
            f2 = 10.0f;
            f3 = 6.0f;
            this.h0.addRoundRect(rectF2, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.h0);
            if (arrayList.size() < this.O) {
                z = true;
            } else {
                z = false;
            }
            this.i0 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (((f1d) arrayList.get(i)).a == null) {
                        this.i0 = true;
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (this.i0) {
                RectF rectF3 = cm.P;
                rectF3.set(O, M3, cm.M(4.0f) + f7, M4);
                b(canvas, rectF3);
            }
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                f1d f1dVar = (f1d) arrayList.get(i3);
                Bitmap bitmap = f1dVar.a;
                if (bitmap != null) {
                    float f8 = (this.M * i2) + O;
                    float M5 = cm.M(6.0f);
                    float f9 = f1dVar.b;
                    if (f9 != 1.0f) {
                        float f10 = f9 + 0.045714285f;
                        f1dVar.b = f10;
                        if (f10 > 1.0f) {
                            f1dVar.b = 1.0f;
                        } else {
                            invalidate();
                        }
                        Paint paint = this.U;
                        paint.setAlpha((int) (i83.h.getInterpolation(f1dVar.b) * 255.0f));
                        canvas.drawBitmap(bitmap, f8, M5, paint);
                    } else {
                        canvas.drawBitmap(bitmap, f8, M5, (Paint) null);
                    }
                }
                i2++;
            }
            Paint paint2 = this.d0;
            canvas.drawRect(O, M3, M, cm.M(46.0f), paint2);
            f4 = M;
            canvas.drawRect(M2, M3, f7, M4, paint2);
            f5 = M2;
            f6 = M3;
            canvas.restore();
        }
        boolean z2 = this.x;
        Paint paint3 = this.a0;
        if (!z2) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            RectF rectF4 = this.R;
            rectF4.set(f4 - cm.O(f2), f6, cm.O(f2) + f5, M4);
            paint3.setAlpha(255);
            canvas2.drawRoundRect(rectF4, cm.O(f3), cm.O(f3), paint3);
            rectF4.set(f4, cm.O(f) + f6, f5, M4 - cm.O(f));
            canvas2.drawRect(rectF4, this.e0);
            canvas2.restore();
            float M6 = cm.M(f);
            float M7 = cm.M(f2);
            float O2 = f4 - ((cm.O(f2) - M6) / f);
            float f11 = (((M4 - f6) - M7) / f) + f6;
            float f12 = M7 + f11;
            rectF4.set(O2, f11, O2 - M6, f12);
            float O3 = cm.O(f3);
            float O4 = cm.O(f3);
            Paint paint4 = this.f0;
            canvas2.drawRoundRect(rectF4, O3, O4, paint4);
            float O5 = ((cm.O(f2) - M6) / f) + f5;
            rectF4.set(O5, f11, M6 + O5, f12);
            canvas2.drawRoundRect(rectF4, cm.O(f3), cm.O(f3), paint4);
        } else {
            canvas2 = canvas;
        }
        float e = this.g0.e(false, 0.0f);
        if (e > 0.0f) {
            c(this.e, e, canvas2, paint3);
        }
        c(this.s, 1.0f - e, canvas2, paint3);
        if (this.x) {
            c(this.f, 1.0f, canvas2, this.b0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.W.set(i, 0, i3, getMeasuredHeight());
            setSystemGestureExclusionRects(this.V);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.S != size) {
            int i3 = 0;
            while (true) {
                arrayList = this.J;
                if (i3 >= arrayList.size()) {
                    break;
                }
                f1d f1dVar = (f1d) arrayList.get(i3);
                if (f1dVar != null && (bitmap = f1dVar.a) != null) {
                    bitmap.recycle();
                }
                i3++;
            }
            arrayList.clear();
            e1d e1dVar = this.K;
            if (e1dVar != null) {
                e1dVar.cancel(true);
                this.K = null;
            }
            invalidate();
            this.S = size;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(g1d g1dVar) {
        this.I = g1dVar;
    }

    public void setMaxProgressDiff(float f) {
        this.P = f;
        float f2 = this.e;
        float f3 = this.d;
        if (f2 - f3 > f) {
            this.e = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.Q = f;
    }

    public void setMode(int i) {
        if (this.T == i) {
            return;
        }
        this.T = i;
        invalidate();
    }

    public void setProgress(float f) {
        float f2 = 0.0f;
        if (this.x && (f <= 0.0f || f >= 1.0f)) {
            f = this.f;
        }
        long j = this.a;
        if (j != 0) {
            f2 = 240.0f / ((float) j);
        }
        float f3 = this.s;
        if (f < f3 && f <= this.d + f2 && f3 + f2 >= this.e) {
            this.g0.e(true, 1.0f);
        }
        this.s = f;
        invalidate();
    }

    public void setRightProgress(float f) {
        this.e = f;
        g1d g1dVar = this.I;
        if (g1dVar != null) {
            ((s01) g1dVar).b(1);
        }
        g1d g1dVar2 = this.I;
        if (g1dVar2 != null) {
            ((s01) g1dVar2).e(this.e);
        }
        g1d g1dVar3 = this.I;
        if (g1dVar3 != null) {
            ((s01) g1dVar3).c(1);
        }
        invalidate();
    }
}
