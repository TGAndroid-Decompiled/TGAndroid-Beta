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
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.l;
public abstract class v3d extends View {
    public static final Object m0 = new Object();
    public int H;
    public int I;
    public int J;
    public float K;
    public float L;
    public boolean M;
    public Rect N;
    public Rect O;
    public int P;
    public Bitmap Q;
    public final ArrayList R;
    public boolean S;
    public t3d T;
    Path U;
    public final Paint V;
    public boolean W;
    public long a;
    public boolean a0;
    public float b;
    public l b0;
    public float c;
    public final a2d c0;
    public final Paint d;
    public final Paint d0;
    public final Paint e;
    private final Path e0;
    public boolean f;
    public int f0;
    public boolean g0;
    public boolean h;
    public Bitmap h0;
    public int i0;
    public final RectF j0;
    public int k0;
    private final Path l0;
    public float n;
    public MediaMetadataRetriever r;
    public u3d s;
    public final ArrayList w;
    public s3d x;
    public long y;

    public v3d(Context context) {
        super(context);
        this.c = 1.0f;
        Paint paint = new Paint();
        this.d = paint;
        Paint paint2 = new Paint();
        this.e = paint2;
        this.w = new ArrayList();
        this.K = 1.0f;
        this.L = 0.0f;
        this.R = new ArrayList();
        Paint paint3 = new Paint(1);
        this.V = paint3;
        this.c0 = new a2d();
        this.d0 = new Paint(1);
        this.e0 = new Path();
        this.f0 = -1;
        this.i0 = -1;
        this.j0 = new RectF();
        this.l0 = new Path();
        paint.setColor(2130706432);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.O(2.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(l8c.v0(null, l8c.U6, false));
        this.P = 0;
        t3d t3dVar = this.T;
        if (t3dVar != null) {
            t3dVar.b();
        }
    }

    public final void a(boolean z) {
        this.k0++;
        synchronized (m0) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = this.r;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                    this.r = null;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (z) {
            int i = 0;
            if (!this.R.isEmpty()) {
                while (i < this.R.size()) {
                    Bitmap bitmap = (Bitmap) this.R.get(i);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    i++;
                }
            } else {
                while (i < this.w.size()) {
                    Bitmap bitmap2 = (Bitmap) this.w.get(i);
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    i++;
                }
            }
        }
        this.R.clear();
        this.w.clear();
        this.i0 = -1;
        s3d s3dVar = this.x;
        if (s3dVar != null) {
            s3dVar.cancel(true);
            this.x = null;
        }
    }

    public final void b(Canvas canvas, int i, Paint paint) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i2 < arrayList.size()) {
                Bitmap bitmap = (Bitmap) arrayList.get(i2);
                if (bitmap != null && !bitmap.isRecycled()) {
                    boolean z = this.M;
                    int i4 = this.H;
                    if (z) {
                        i4 /= 2;
                    }
                    int i5 = i4 * i3;
                    if (z) {
                        this.O.set(i5, i, cn.M(28.0f) + i5, cn.M(32.0f) + i);
                        canvas.drawBitmap(bitmap, this.N, this.O, paint);
                    } else {
                        canvas.drawBitmap(bitmap, i5, i, paint);
                    }
                }
                i3++;
                i2++;
            } else {
                return;
            }
        }
    }

    public final void c(int i) {
        MediaMetadataRetriever mediaMetadataRetriever = this.r;
        ArrayList arrayList = this.R;
        if (mediaMetadataRetriever == null && (i != 0 || arrayList.isEmpty())) {
            return;
        }
        if (i == 0) {
            if (this.M) {
                int M = cn.M(56.0f);
                this.H = M;
                this.I = M;
                this.J = Math.max(1, (int) Math.ceil((getMeasuredWidth() - cn.M(16.0f)) / (this.I / 2.0f)));
            } else {
                this.I = cn.M(40.0f);
                this.J = Math.max(1, (getMeasuredWidth() - cn.M(16.0f)) / this.I);
                this.H = (int) Math.ceil((getMeasuredWidth() - cn.M(16.0f)) / this.J);
            }
            this.y = this.a / this.J;
            if (!arrayList.isEmpty()) {
                float size = arrayList.size() / this.J;
                float f = 0.0f;
                for (int i2 = 0; i2 < this.J; i2++) {
                    this.w.add((Bitmap) arrayList.get((int) f));
                    f += size;
                }
                this.S = true;
                return;
            }
        }
        this.S = false;
        s3d s3dVar = new s3d(this);
        this.x = s3dVar;
        s3dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Integer.valueOf(i), null, null);
    }

    public final void d() {
        if (this.S) {
            ArrayList arrayList = this.w;
            if (!arrayList.isEmpty() && getMeasuredWidth() != 0 && this.f0 != arrayList.size()) {
                RectF rectF = new RectF();
                g(rectF);
                int max = Math.max(1, Math.round(rectF.width() / Math.max(2.0f, cn.p * 0.75f)));
                int max2 = Math.max(1, Math.round(rectF.height() / Math.max(2.0f, cn.p * 0.75f)));
                a2d a2dVar = this.c0;
                a2dVar.k = cn.M(9.0f);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.scale(max / rectF.width(), max2 / rectF.height());
                    canvas.translate(-rectF.left, -rectF.top);
                    Path path = new Path();
                    path.addRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), Path.Direction.CW);
                    canvas.clipPath(path);
                    b(canvas, (int) rectF.top, new Paint(2));
                    a2dVar.c(createBitmap, rectF, e(), f());
                    createBitmap.recycle();
                    this.f0 = arrayList.size();
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
        }
    }

    public final float e() {
        return (getMeasuredWidth() - cn.M(24.0f)) * this.b;
    }

    public final float f() {
        return ((getMeasuredWidth() - cn.M(24.0f)) * this.c) + cn.M(24.0f);
    }

    public final void g(RectF rectF) {
        int measuredHeight = (getMeasuredHeight() - cn.M(32.0f)) >> 1;
        rectF.set(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight() - measuredHeight);
    }

    public float getLeftProgress() {
        return this.b;
    }

    public float getRightProgress() {
        return this.c;
    }

    public long getVideoLength() {
        return this.a;
    }

    public final void h(boolean z) {
        boolean d;
        l lVar;
        d();
        float e = e();
        float f = f();
        a2d a2dVar = this.c0;
        if (a2dVar.e == null) {
            d = false;
        } else {
            d = a2dVar.d(e, f, ((float) (SystemClock.uptimeMillis() - a2dVar.g)) / 1000.0f);
        }
        if (d && (lVar = this.b0) != null) {
            lVar.invalidate();
        }
        if (z && !this.g0) {
            try {
                performHapticFeedback(4, 2);
            } catch (Exception unused) {
            }
        }
        this.g0 = z;
    }

    @Override
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        l lVar;
        boolean z = this.a0;
        Paint paint = this.e;
        float f2 = 32.0f;
        ArrayList arrayList = this.w;
        if (z) {
            int measuredHeight = (getMeasuredHeight() - cn.M(32.0f)) >> 1;
            if (arrayList.isEmpty() && this.x == null) {
                c(0);
            }
            if (!arrayList.isEmpty()) {
                float e = e();
                float f3 = f();
                float M = cn.M(32.0f);
                RectF rectF = cn.P;
                float f4 = measuredHeight;
                rectF.set(e, f4, Math.max(e + M, f3), f4 + M);
                canvas.save();
                this.e0.rewind();
                float f5 = M / 2.0f;
                this.e0.addRoundRect(rectF, Math.min(f5, cn.M(9.0f)), Math.min(f5, cn.M(9.0f)), Path.Direction.CW);
                canvas.clipPath(this.e0);
                if (!this.S) {
                    canvas.drawRect(rectF, paint);
                }
                b(canvas, measuredHeight, null);
                canvas.restore();
                Paint paint2 = this.d0;
                paint2.setColor(-1);
                float O = cn.O(3.0f);
                float O2 = cn.O(12.0f);
                float f6 = f4 + f5;
                float O3 = cn.O(10.0f);
                float f7 = e + O3;
                float f8 = O2 / 2.0f;
                float f9 = f6 - f8;
                float f10 = f6 + f8;
                rectF.set(f7, f9, f7 + O, f10);
                float f11 = O / 2.0f;
                canvas.drawRoundRect(rectF, f11, f11, paint2);
                float f12 = f3 - O3;
                rectF.set(f12 - O, f9, f12, f10);
                canvas.drawRoundRect(rectF, f11, f11, paint2);
                if (this.c0.a() && (lVar = this.b0) != null) {
                    lVar.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        if (this.W) {
            canvas.save();
            Path path = this.U;
            if (path != null) {
                canvas.clipPath(path);
            }
        }
        float measuredWidth = getMeasuredWidth() - cn.M(24.0f);
        int M2 = cn.M(12.0f) + ((int) (this.b * measuredWidth));
        int M3 = cn.M(12.0f) + ((int) (measuredWidth * this.c));
        int measuredHeight2 = (getMeasuredHeight() - cn.M(32.0f)) >> 1;
        if (arrayList.isEmpty() && this.x == null) {
            c(0);
        }
        if (!arrayList.isEmpty()) {
            if (!this.S) {
                canvas.drawRect(0.0f, measuredHeight2, getMeasuredWidth(), getMeasuredHeight() - measuredHeight2, paint);
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < arrayList.size()) {
                Bitmap bitmap = (Bitmap) arrayList.get(i2);
                if (bitmap != null && !bitmap.isRecycled()) {
                    boolean z2 = this.M;
                    int i4 = this.H;
                    if (z2) {
                        i4 /= 2;
                    }
                    int i5 = i4 * i3;
                    if (z2) {
                        f = f2;
                        this.O.set(i5, measuredHeight2, cn.M(28.0f) + i5, cn.M(f) + measuredHeight2);
                        canvas.drawBitmap(bitmap, this.N, this.O, (Paint) null);
                    } else {
                        f = f2;
                        canvas.drawBitmap(bitmap, i5, measuredHeight2, (Paint) null);
                    }
                } else {
                    f = f2;
                }
                i3++;
                i2++;
                f2 = f;
            }
            float f13 = measuredHeight2;
            Paint paint3 = this.d;
            canvas.drawRect(0.0f, f13, M2, getMeasuredHeight() - measuredHeight2, paint3);
            canvas.drawRect(M3, f13, getMeasuredWidth(), getMeasuredHeight() - measuredHeight2, paint3);
            Paint paint4 = this.V;
            canvas.drawLine(M2 - cn.M(4.0f), cn.M(10.0f) + measuredHeight2, M2 - cn.M(4.0f), yz6.y(10.0f, getMeasuredHeight(), measuredHeight2), paint4);
            canvas.drawLine(cn.M(4.0f) + M3, cn.M(10.0f) + measuredHeight2, cn.M(4.0f) + M3, yz6.y(10.0f, getMeasuredHeight(), measuredHeight2), paint4);
            if (this.W) {
                canvas.restore();
                return;
            }
            int measuredHeight3 = getMeasuredHeight() - (measuredHeight2 << 1);
            int measuredWidth2 = getMeasuredWidth();
            if (cn.M(6.0f) != this.P) {
                this.P = cn.M(6.0f);
                this.Q = Bitmap.createBitmap(cn.M(6.0f), cn.M(6.0f), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.Q);
                Paint paint5 = new Paint(1);
                paint5.setColor(0);
                paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas2.drawColor(l8c.v0(null, l8c.De, false));
                float f14 = this.P;
                canvas2.drawCircle(f14, f14, f14, paint5);
            }
            int i6 = this.P >> 1;
            canvas.save();
            canvas.drawBitmap(this.Q, 0.0f, f13, (Paint) null);
            float f15 = (measuredHeight3 + measuredHeight2) - i6;
            canvas.rotate(-90.0f, i6, f15);
            canvas.drawBitmap(this.Q, 0.0f, i - this.P, (Paint) null);
            canvas.restore();
            canvas.save();
            float f16 = measuredWidth2 - i6;
            canvas.rotate(180.0f, f16, f15);
            Bitmap bitmap2 = this.Q;
            int i7 = this.P;
            canvas.drawBitmap(bitmap2, measuredWidth2 - i7, i - i7, (Paint) null);
            canvas.restore();
            canvas.save();
            canvas.rotate(90.0f, f16, measuredHeight2 + i6);
            canvas.drawBitmap(this.Q, measuredWidth2 - this.P, f13, (Paint) null);
            canvas.restore();
        } else if (this.W) {
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.W) {
            Path path = this.U;
            if (path == null) {
                path = new Path();
                this.U = path;
            }
            path.rewind();
            int measuredHeight = (getMeasuredHeight() - cn.M(32.0f)) >> 1;
            RectF rectF = cn.P;
            rectF.set(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight() - measuredHeight);
            this.U.addRoundRect(rectF, cn.M(7.0f), cn.M(7.0f), Path.Direction.CCW);
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(u3d u3dVar) {
        this.s = u3dVar;
    }

    public void setKeyframes(ArrayList<Bitmap> arrayList) {
        ArrayList arrayList2 = this.R;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    public void setMaxProgressDiff(float f) {
        this.K = f;
        float f2 = this.c;
        float f3 = this.b;
        if (f2 - f3 > f) {
            this.c = f3 + f;
            invalidate();
        }
    }

    public void setMinProgressDiff(float f) {
        this.L = f;
    }

    public void setRoundFrames(boolean z) {
        this.M = z;
        if (z) {
            this.N = new Rect(cn.M(14.0f), cn.M(14.0f), cn.M(42.0f), cn.M(42.0f));
            this.O = new Rect();
        }
    }

    public void setTimeHintView(t3d t3dVar) {
        this.T = t3dVar;
    }

    public void setVideoPath(String str) {
        a(false);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        this.r = mediaMetadataRetriever;
        this.b = 0.0f;
        this.c = 1.0f;
        try {
            mediaMetadataRetriever.setDataSource(str);
            this.a = Long.parseLong(this.r.extractMetadata(9));
        } catch (Exception e) {
            tk4.g(e, true);
        }
        invalidate();
    }
}
