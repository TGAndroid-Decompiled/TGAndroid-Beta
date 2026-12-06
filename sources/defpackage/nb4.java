package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class nb4 extends FrameLayout {
    public final gf0 a;
    public final n55 b;
    public final int c;
    public final qb4 d;

    public nb4(qb4 qb4Var, Context context) {
        super(context);
        this.d = qb4Var;
        n55 n55Var = new n55();
        this.b = n55Var;
        boolean z = qb4Var.f;
        nvb nvbVar = qb4Var.a;
        if (!z) {
            this.c = ul.M(150.0f);
            gf0 gf0Var = new gf0(context);
            this.a = gf0Var;
            gf0Var.setRoundRadius((int) (ul.M(65.0f) / 2.0f));
            addView(gf0Var, n0f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = uic.h(uic.t0).f();
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.q(f);
            gf0Var.getImageReceiver().U(f, uc0Var, null);
            TextView textView = new TextView(context);
            gu2.s(textView, 1, 20.0f);
            er8.x(textView, svb.G6, nvbVar, null, 2131743402);
            addView(textView, n0f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            n55Var.m = true;
            n55Var.a = true;
            n55Var.d(svb.x0(null, svb.Bk, false), svb.x0(null, svb.Ak, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = n55Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(ul.O(3.3f));
        } else if (z) {
            xb xbVar = new xb(context, (byte) 2);
            addView(xbVar, n0f.e(-1, 190, 55));
            mb4 mb4Var = new mb4(context, 1, 1, (byte) 0);
            mb4Var.setStarParticlesView(xbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = svb.Bk;
            canvas.drawColor(qo2.f(0.5f, svb.w0(i, nvbVar), svb.w0(svb.h5, nvbVar)));
            mb4Var.setBackgroundBitmap(createBitmap);
            ew4 ew4Var = mb4Var.b;
            ew4Var.z = i;
            ew4Var.A = svb.Ak;
            ew4Var.b();
            addView(mb4Var, n0f.e(160, 160, 1));
            mb4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(ul.o());
            er8.x(textView2, svb.G6, nvbVar, null, 2131743847);
            textView2.setGravity(17);
            addView(textView2, n0f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            er8.x(textView3, svb.z6, nvbVar, null, 2131743843);
            textView3.setGravity(17);
            addView(textView3, n0f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = ul.Q;
            this.a.getHitRect(rect);
            RectF rectF = ul.P;
            rectF.set(rect);
            rectF.inset(-ul.M(5.0f), -ul.M(5.0f));
            n55 n55Var = this.b;
            n55Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(ul.P, f2, ((51.42857f + f) - 5.0f) - f2, false, n55Var.c);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
