package defpackage;

import android.app.Activity;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
public final class k54 extends View {
    public static final long j0 = System.currentTimeMillis();
    public static final String[] k0 = new String[100];
    public float H;
    public long I;
    public final RectF J;
    public float K;
    public float L;
    public final x3a M;
    private final Path N;
    public float O;
    public final RectF P;
    public final RectF Q;
    public final WeakHashMap R;
    private final Path S;
    public final int[] T;
    public LinearGradient U;
    public final Paint V;
    public final Paint.FontMetrics W;
    public final c89 a;
    public ng9 a0;
    public fh9 b;
    public float b0;
    public final Paint c;
    public float c0;
    public final Paint d;
    public float d0;
    public final TextPaint e;
    public long e0;
    public final int[] f;
    public long f0;
    public boolean g0;
    public final int[] h;
    public final int[] h0;
    public final RectF i0;
    public final HashMap n;
    public final ArrayList r;
    public final ArrayList s;
    public final ArrayList w;
    public float x;
    public float y;

    public k54(Activity activity, c89 c89Var) {
        super(activity);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new int[2];
        this.h = new int[2];
        this.n = new HashMap();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.J = new RectF();
        this.K = Float.NaN;
        this.L = -1.0f;
        this.M = new x3a();
        this.N = new Path();
        this.O = Float.NaN;
        this.P = new RectF();
        this.Q = new RectF();
        this.R = new WeakHashMap();
        this.S = new Path();
        this.T = new int[2];
        this.V = new Paint(1);
        this.W = new Paint.FontMetrics();
        this.b0 = Float.NaN;
        this.d0 = 0.45f;
        this.h0 = new int[2];
        this.i0 = new RectF();
        this.a = c89Var;
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(10.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.STROKE);
    }

    public static float b(long j, float[] fArr) {
        float min = Math.min(1.0f, ((float) (j - fArr[2])) / 180.0f);
        float f = fArr[1];
        float max = 1.0f - Math.max(0.0f, Math.min(1.0f, min));
        return ((1.0f - ((max * max) * max)) * (fArr[0] - f)) + f;
    }

    public final boolean a(android.graphics.Canvas r38, android.view.ViewGroup r39, java.util.ArrayList r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.a(android.graphics.Canvas, android.view.ViewGroup, java.util.ArrayList, long):boolean");
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (this.y >= 0.5f) {
            if (this.J.contains(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getActionMasked() == 1) {
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = this.r;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        j54 j54Var = (j54) arrayList.get(i);
                        if (!j54Var.d) {
                            if (Math.abs(motionEvent.getX() - j54Var.b) < an.M(34.0f) / 2.0f) {
                                vh9 vh9Var = ((hh9) this.a.b).d;
                                ArrayList arrayList2 = vh9Var.M;
                                if (i2 >= 0 && i2 < arrayList2.size()) {
                                    arrayList2.remove(i2);
                                    vh9Var.c();
                                    vh9Var.i0();
                                }
                                invalidate();
                                return true;
                            }
                            i2++;
                        }
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
