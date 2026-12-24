package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.ui.LaunchActivity;
public final class t05 extends View {
    public View H;
    public r05 I;
    public final AtomicBoolean J;
    public final AtomicBoolean K;
    public final Handler L;
    public final z04 M;
    public int a;
    public long b;
    public int c;
    public e22 d;
    public final AtomicInteger e;
    public int f;
    public final Paint h;
    public final Paint n;
    public WindowManager r;
    public WindowManager.LayoutParams s;
    public Window w;
    public HandlerThread x;
    public q05 y;

    public t05(LaunchActivity launchActivity) {
        super(launchActivity.getApplicationContext());
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.e = new AtomicInteger(0);
        this.f = 0;
        Paint paint = new Paint(1);
        this.h = paint;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.J = new AtomicBoolean(false);
        this.K = new AtomicBoolean(false);
        this.L = new Handler(Looper.getMainLooper());
        this.M = new z04(this, (byte) 11);
        paint.setColor(-1342177280);
        paint2.setColor(-1);
        paint2.setTextSize(cn.M(9.0f));
        paint2.setFakeBoldText(true);
        paint2.setTypeface(cn.r1("fonts/rmono.ttf"));
        setWillNotDraw(false);
    }

    public static t05 a(LaunchActivity launchActivity, if6 if6Var) {
        t05 t05Var = new t05(launchActivity);
        t05Var.setObservedView(if6Var);
        t05Var.r = (WindowManager) launchActivity.getSystemService("window");
        t05Var.w = launchActivity.getWindow();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2, 792, -3);
        t05Var.s = layoutParams;
        layoutParams.gravity = 8388627;
        int M = cn.M(12.0f);
        WindowManager.LayoutParams layoutParams2 = t05Var.s;
        layoutParams2.x = M;
        layoutParams2.y = M;
        layoutParams2.width = cn.M(260.0f);
        t05Var.r.addView(t05Var, t05Var.s);
        t05Var.K.set(true);
        if (t05Var.J.getAndSet(true)) {
            return t05Var;
        }
        HandlerThread handlerThread = new HandlerThread("FrameMetrics");
        t05Var.x = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(t05Var.x.getLooper());
        ?? obj = new Object();
        t05Var.y = obj;
        t05Var.w.addOnFrameMetricsAvailableListener(obj, handler);
        t05Var.d = new e22(t05Var, (byte) 1);
        Choreographer.getInstance().postFrameCallback(t05Var.d);
        View view = t05Var.H;
        if (view != null) {
            t05Var.I = new r05(t05Var, (byte) 0);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnDrawListener(t05Var.I);
            }
        }
        t05Var.L.post(t05Var.M);
        return t05Var;
    }

    public static void c(FrameMetrics frameMetrics) {
        s05[] values;
        for (s05 s05Var : s05.values()) {
            if (Build.VERSION.SDK_INT >= s05Var.c) {
                long metric = frameMetrics.getMetric(s05Var.a);
                s05Var.d = metric;
                if (metric >= 0) {
                    double d = metric / 1000000.0d;
                    double d2 = s05Var.e;
                    if (d2 != 0.0d) {
                        d = ((d - d2) * 0.05d) + d2;
                    }
                    s05Var.e = d;
                }
            } else {
                s05Var.d = Long.MIN_VALUE;
            }
        }
    }

    public final void b() {
        q05 q05Var;
        this.J.set(false);
        this.L.removeCallbacks(this.M);
        Window window = this.w;
        if (window != null && (q05Var = this.y) != null) {
            window.removeOnFrameMetricsAvailableListener(q05Var);
        }
        if (this.d != null) {
            Choreographer.getInstance().removeFrameCallback(this.d);
            this.d = null;
        }
        View view = this.H;
        if (view != null && this.I != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.I);
            }
            this.I = null;
        }
        HandlerThread handlerThread = this.x;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        if (this.r != null && this.K.getAndSet(false)) {
            try {
                this.r.removeViewImmediate(this);
            } catch (Throwable unused) {
            }
        }
        this.r = null;
        this.s = null;
        this.w = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        String str;
        boolean z;
        String format;
        double d;
        t05 t05Var = this;
        float M2 = cn.M(8.0f);
        float M3 = cn.M(11.0f);
        int length = s05.values().length + 9;
        if (t05Var.getWidth() > 0) {
            M = t05Var.getWidth();
        } else {
            M = cn.M(260.0f);
        }
        canvas.drawRoundRect(0.0f, 0.0f, M, (length * M3) + (2.0f * M2), cn.M(10.0f), cn.M(10.0f), t05Var.h);
        float f = M2 + M3;
        s05[] values = s05.values();
        int length2 = values.length;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        float f2 = M3;
        long j = 0;
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            float f3 = f2;
            Paint paint = t05Var.n;
            if (i < length2) {
                int i2 = length2;
                s05 s05Var = values[i];
                int i3 = i;
                if (Build.VERSION.SDK_INT >= s05Var.c) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = s05Var.b;
                long j5 = j4;
                if (z) {
                    long j6 = s05Var.d;
                    if (j6 >= 0) {
                        format = String.format(Locale.US, "%-16s : %5.2f / %5.2f ms", str2, Double.valueOf(j6 / 1000000.0d), Double.valueOf(s05Var.e));
                        switch (s05Var.ordinal()) {
                            case 0:
                            case 7:
                                j4 = j5 + s05Var.d;
                                d2 += s05Var.e;
                                continue;
                                canvas.drawText(format, M2, f, paint);
                                f += f3;
                                i = i3 + 1;
                                t05Var = this;
                                f2 = f3;
                                length2 = i2;
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                j += s05Var.d;
                                d3 += s05Var.e;
                                break;
                            case 5:
                                long j7 = s05Var.d;
                                j += j7;
                                d = s05Var.e;
                                d3 += d;
                                j2 += j7;
                                d5 += d;
                                break;
                            case 6:
                                j2 += s05Var.d;
                                d = s05Var.e;
                                d5 += d;
                                break;
                            case 8:
                                j3 += s05Var.d;
                                d4 += s05Var.e;
                                break;
                        }
                        j4 = j5;
                        canvas.drawText(format, M2, f, paint);
                        f += f3;
                        i = i3 + 1;
                        t05Var = this;
                        f2 = f3;
                        length2 = i2;
                    }
                }
                format = String.format(Locale.US, "%-16s : n/a", str2);
                j4 = j5;
                canvas.drawText(format, M2, f, paint);
                f += f3;
                i = i3 + 1;
                t05Var = this;
                f2 = f3;
                length2 = i2;
            } else {
                long j8 = j4;
                long max = Math.max(j, Math.max(j2, j3));
                double d6 = d4;
                long j9 = j3;
                double d7 = d5;
                long j10 = j2;
                double d8 = d3;
                double max2 = Math.max(d8, Math.max(d7, d6));
                float f4 = f + f3;
                Locale locale = Locale.US;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "ui", Double.valueOf(j / 1000000.0d), Double.valueOf(d8)), M2, f4, paint);
                float f5 = f4 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "rt", Double.valueOf(j10 / 1000000.0d), Double.valueOf(d7)), M2, f5, paint);
                float f6 = f5 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "gpu", Double.valueOf(j9 / 1000000.0d), Double.valueOf(d6)), M2, f6, paint);
                float f7 = f6 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "other", Double.valueOf(j8 / 1000000.0d), Double.valueOf(d2)), M2, f7, paint);
                float f8 = f7 + f3;
                canvas.drawText(String.format(locale, "%-16s : %5.2f / %5.2f ms", "frame", Double.valueOf(max / 1000000.0d), Double.valueOf(max2)), M2, f8, paint);
                float f9 = f8 + f3 + f3;
                canvas.drawText(String.format(locale, "%-16s : %d /s", "vsync", Integer.valueOf(this.c)), M2, f9, paint);
                float f10 = f9 + f3;
                if (this.H != null) {
                    str = "onDraw";
                } else {
                    str = "onDraw (none)";
                }
                canvas.drawText(String.format(locale, "%-16s : %d /s", str, Integer.valueOf(this.f)), M2, f10, paint);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(210.0f), ((s05.values().length + 9) * cn.M(11.0f)) + (cn.M(8.0f) << 1));
    }

    public void setObservedView(View view) {
        View view2;
        View view3 = this.H;
        if (view3 != null && this.I != null) {
            ViewTreeObserver viewTreeObserver = view3.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.I);
            }
            this.I = null;
        }
        this.H = view;
        if (this.J.get() && (view2 = this.H) != null) {
            this.I = new r05(this, (byte) 0);
            ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.addOnDrawListener(this.I);
            }
        }
    }
}
