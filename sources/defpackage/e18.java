package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class e18 extends View {
    public final OverScroller E;
    public ValueAnimator F;
    public final Paint G;
    public final Paint H;
    public final Paint I;
    public final Rect J;
    public final RectF K;
    public long L;
    public long M;
    public d18 N;
    public int O;
    public int P;
    public String Q;
    public j4c a;
    public int b;
    public int c;
    public double d;
    public double e;
    public float f;
    public final cy4 h;
    public final HashSet n;
    public final HashMap r;
    public volatile HashSet s;
    public final ThreadPoolExecutor w;
    public final GestureDetector x;
    public final ScaleGestureDetector y;

    public e18(Context context) {
        super(context);
        this.c = -856087;
        this.d = 0.5d;
        this.e = 0.5d;
        this.f = 1.5f;
        this.n = new HashSet();
        this.r = new HashMap();
        this.s = new HashSet();
        this.G = new Paint(2);
        Paint paint = new Paint(1);
        this.H = paint;
        Paint paint2 = new Paint();
        this.I = paint2;
        this.J = new Rect();
        this.K = new RectF();
        this.h = new cy4(Math.max(16384, ((int) (Runtime.getRuntime().maxMemory() / 1024)) / 6), (byte) 2);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.w = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.E = new OverScroller(context);
        this.x = new GestureDetector(context, new ro3(this, (byte) 2));
        this.y = new ScaleGestureDetector(context, new c18(this, (byte) 0));
        paint.setColor(-1);
        paint.setTextSize(bm.M(11.0f));
        paint.setTypeface(Typeface.MONOSPACE);
        paint2.setColor(-1728053248);
    }

    public static double a(int[] iArr, double d, double d2, int i) {
        double abs = Math.abs((iArr[0] + 0.5d) - d);
        double min = Math.min(abs, i - abs);
        double d3 = (iArr[1] + 0.5d) - d2;
        return (d3 * d3) + (min * min);
    }

    public final void b(Canvas canvas, int i, int i2, int i3) {
        int i4;
        int i5;
        Bitmap bitmap;
        int i6 = this.a.d;
        for (int i7 = 1; i7 < i; i7++) {
            int i8 = i - i7;
            synchronized (this.h) {
                i4 = i2 >> i7;
                i5 = i3 >> i7;
                bitmap = (Bitmap) this.h.get(Long.valueOf((i8 << 58) | (i4 << 29) | i5));
            }
            if (bitmap != null) {
                int max = Math.max(1, i6 >> i7);
                int i9 = (i2 - (i4 << i7)) * max;
                int i10 = (i3 - (i5 << i7)) * max;
                this.J.set(i9, i10, i9 + max, max + i10);
                canvas.drawBitmap(bitmap, this.J, this.K, this.G);
                return;
            }
        }
    }

    public final void c(float f, float f2) {
        double f3 = f();
        double d = (f / f3) + this.d;
        this.d = d;
        this.e = (f2 / f3) + this.e;
        this.d = d - Math.floor(d);
        this.e = Math.max(0.0d, Math.min(1.0d, this.e));
        d18 d18Var = this.N;
        if (d18Var != null) {
            ((y08) ((rq6) d18Var).b).c0();
        }
        invalidate();
    }

    @Override
    public final void computeScroll() {
        OverScroller overScroller = this.E;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            c(currX - this.O, currY - this.P);
            this.O = currX;
            this.P = currY;
            postInvalidateOnAnimation();
        }
    }

    public final void d(final int i, final int i2, final int i3, final long j) {
        final j4c j4cVar = this.a;
        final int i4 = this.b;
        synchronized (this.n) {
            if (this.n.contains(Long.valueOf(j))) {
                return;
            }
            Long l = (Long) this.r.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() < 3000) {
                postInvalidateDelayed(3000L);
                return;
            }
            this.n.add(Long.valueOf(j));
            this.w.execute(new Runnable() {
                @Override
                public final void run() {
                    e18 e18Var = e18.this;
                    int i5 = i4;
                    long j2 = j;
                    j4c j4cVar2 = j4cVar;
                    int i6 = i;
                    int i7 = i2;
                    int i8 = i3;
                    try {
                        if (i5 == e18Var.b && e18Var.s.contains(Long.valueOf(j2))) {
                            long currentTimeMillis = System.currentTimeMillis();
                            Bitmap g = j4cVar2.g(i6, i7, i8);
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            if (i5 != e18Var.b) {
                                synchronized (e18Var.n) {
                                    e18Var.n.remove(Long.valueOf(j2));
                                }
                                return;
                            }
                            synchronized (e18Var.h) {
                                e18Var.h.put(Long.valueOf(j2), g);
                            }
                            e18Var.L++;
                            e18Var.M += currentTimeMillis2;
                            e18Var.postInvalidate();
                            synchronized (e18Var.n) {
                                e18Var.n.remove(Long.valueOf(j2));
                            }
                            return;
                        }
                        synchronized (e18Var.n) {
                            e18Var.n.remove(Long.valueOf(j2));
                        }
                    } catch (Throwable th) {
                        try {
                            zf4.d("map tile " + i6 + "/" + i7 + "/" + i8 + " failed: " + th);
                            synchronized (e18Var.n) {
                                e18Var.r.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                e18Var.postInvalidateDelayed(3000L);
                                synchronized (e18Var.n) {
                                    e18Var.n.remove(Long.valueOf(j2));
                                }
                            }
                        } catch (Throwable th2) {
                            synchronized (e18Var.n) {
                                e18Var.n.remove(Long.valueOf(j2));
                                throw th2;
                            }
                        }
                    }
                }
            });
        }
    }

    public final void e(double d, double d2, float f) {
        this.d = (d2 + 180.0d) / 360.0d;
        double sin = Math.sin(Math.toRadians(Math.max(-85.0511d, Math.min(85.0511d, d))));
        this.e = 0.5d - (Math.log((sin + 1.0d) / (1.0d - sin)) / 12.566370614359172d);
        this.f = Math.max(0.0f, Math.min(19.0f, f));
        d18 d18Var = this.N;
        if (d18Var != null) {
            ((y08) ((rq6) d18Var).b).c0();
        }
        invalidate();
    }

    public final double f() {
        int M;
        j4c j4cVar = this.a;
        if (j4cVar != null) {
            M = j4cVar.d;
        } else {
            M = bm.M(256.0f);
        }
        return Math.pow(2.0d, this.f) * M * 2.0d;
    }

    public final void g(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(19.0f, f));
        double f4 = f();
        double width = ((f2 - (getWidth() / 2.0f)) / f4) + this.d;
        double d = this.e;
        this.f = max;
        double f5 = f();
        this.d = width - ((f2 - (getWidth() / 2.0f)) / f5);
        this.e = (((f3 - (getHeight() / 2.0f)) / f4) + d) - ((f3 - (getHeight() / 2.0f)) / f5);
        double d2 = this.d;
        this.d = d2 - Math.floor(d2);
        this.e = Math.max(0.0d, Math.min(1.0d, this.e));
        d18 d18Var = this.N;
        if (d18Var != null) {
            ((y08) ((rq6) d18Var).b).c0();
        }
        invalidate();
    }

    public double getCenterLat() {
        return Math.toDegrees(Math.atan(Math.sinh((1.0d - (this.e * 2.0d)) * 3.141592653589793d)));
    }

    public double getCenterLon() {
        return (this.d * 360.0d) - 180.0d;
    }

    public String getRenderStats() {
        String str;
        if (this.L == 0) {
            return "-";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.L);
        sb.append(" tiles, avg ");
        sb.append(this.M / this.L);
        sb.append(" ms\n  ");
        j4c j4cVar = this.a;
        if (j4cVar != null) {
            synchronized (j4cVar.h) {
                long[] jArr = j4cVar.h;
                long j = jArr[0];
                if (j == 0) {
                    str = "-";
                } else {
                    Locale locale = Locale.US;
                    Double valueOf = Double.valueOf((jArr[1] / 1000000.0d) / j);
                    long[] jArr2 = j4cVar.h;
                    Double valueOf2 = Double.valueOf((jArr2[2] / 1000000.0d) / jArr2[0]);
                    long[] jArr3 = j4cVar.h;
                    str = String.format(locale, "data %.0f, geom %.0f, labels %.0f ms", valueOf, valueOf2, Double.valueOf((jArr3[3] / 1000000.0d) / jArr3[0]));
                }
            }
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    public float getZoom() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        j4c j4cVar;
        int floor;
        Bitmap bitmap;
        canvas.drawColor(this.c);
        if (this.a != null) {
            int floor2 = ((int) Math.floor(this.f)) + 1;
            final int i = 1 << floor2;
            float pow = (float) (Math.pow(2.0d, this.f - floor) * j4cVar.d);
            double d = i;
            double d2 = pow;
            double d3 = d * d2;
            float f = pow;
            double width = (getWidth() / 2.0d) - (this.d * d3);
            double height = (getHeight() / 2.0d) - (this.e * d3);
            int floor3 = (int) Math.floor((-width) / d2);
            int floor4 = (int) Math.floor((getWidth() - width) / d2);
            int min = Math.min(i - 1, (int) Math.floor((getHeight() - height) / d2));
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (int max = Math.max(0, (int) Math.floor((-height) / d2)); max <= min; max++) {
                int i2 = floor3;
                while (i2 <= floor4) {
                    int i3 = min;
                    int i4 = ((i2 % i) + i) % i;
                    double d4 = width;
                    long j = (floor2 << 58) | (i4 << 29) | max;
                    hashSet.add(Long.valueOf(j));
                    float f2 = (float) ((i2 * d2) + d4);
                    float f3 = f;
                    float f4 = (float) ((max * d2) + height);
                    int i5 = i2;
                    double d5 = d2;
                    this.K.set(f2, f4, f2 + f3, f4 + f3);
                    synchronized (this.h) {
                        bitmap = (Bitmap) this.h.get(Long.valueOf(j));
                    }
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, this.K, this.G);
                    } else {
                        arrayList.add(new int[]{i4, max});
                        b(canvas, floor2, i4, max);
                    }
                    i2 = i5 + 1;
                    f = f3;
                    min = i3;
                    width = d4;
                    d2 = d5;
                }
            }
            this.s = hashSet;
            final double d6 = this.d * d;
            final double d7 = this.e * d;
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(Object obj, Object obj2) {
                    double d8 = d6;
                    double d9 = d7;
                    int i6 = i;
                    return Double.compare(e18.a((int[]) obj2, d8, d9, i6), e18.a((int[]) obj, d8, d9, i6));
                }
            });
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                int i7 = i6 + 1;
                int[] iArr = (int[]) arrayList.get(i6);
                int i8 = iArr[0];
                int i9 = iArr[1];
                int i10 = floor2;
                d(i10, i8, i9, (floor2 << 58) | (i8 << 29) | i9);
                floor2 = i10;
                i6 = i7;
            }
            Paint paint = this.H;
            String str = this.Q;
            if (str != null) {
                String[] split = str.split("\n");
                float textSize = paint.getTextSize() * 1.25f;
                float M = bm.M(6.0f);
                float f5 = 0.0f;
                for (String str2 : split) {
                    f5 = Math.max(f5, paint.measureText(str2));
                }
                float paddingTop = getPaddingTop() + M;
                float f6 = M * 2.0f;
                canvas.drawRect(M, paddingTop, f5 + (3.0f * M), (split.length * textSize) + paddingTop + f6, this.I);
                float ascent = (paddingTop + M) - paint.ascent();
                for (String str3 : split) {
                    canvas.drawText(str3, f6, ascent, paint);
                    ascent += textSize;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector = this.y;
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (!scaleGestureDetector.isInProgress()) {
            this.x.onTouchEvent(motionEvent);
            return true;
        }
        return true;
    }

    public void setDebugText(String str) {
        this.Q = str;
        invalidate();
    }

    public void setListener(d18 d18Var) {
        this.N = d18Var;
    }

    public void setRenderer(j4c j4cVar) {
        this.a = j4cVar;
        this.b++;
        synchronized (this.h) {
            this.h.evictAll();
        }
        synchronized (this.n) {
            this.n.clear();
            this.r.clear();
        }
        if (j4cVar != null) {
            this.c = j4cVar.d();
        }
        this.M = 0L;
        this.L = 0L;
        invalidate();
    }
}
