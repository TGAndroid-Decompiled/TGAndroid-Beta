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
public final class rb4 extends FrameLayout {
    public final lf0 a;
    public final r65 b;
    public final int c;
    public final ub4 d;

    public rb4(ub4 ub4Var, Context context) {
        super(context);
        this.d = ub4Var;
        r65 r65Var = new r65();
        this.b = r65Var;
        boolean z = ub4Var.f;
        iwb iwbVar = ub4Var.a;
        if (!z) {
            this.c = bm.M(150.0f);
            lf0 lf0Var = new lf0(context);
            this.a = lf0Var;
            lf0Var.setRoundRadius((int) (bm.M(65.0f) / 2.0f));
            addView(lf0Var, k1f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = njc.h(njc.t0).f();
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.q(f);
            lf0Var.getImageReceiver().U(f, zc0Var, null);
            TextView textView = new TextView(context);
            lu2.s(textView, 1, 20.0f);
            js8.x(textView, nwb.G6, iwbVar, null, 2131743393);
            addView(textView, k1f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            r65Var.m = true;
            r65Var.a = true;
            r65Var.d(nwb.x0(null, nwb.Bk, false), nwb.x0(null, nwb.Ak, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = r65Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(bm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, k1f.e(-1, 190, 55));
            qb4 qb4Var = new qb4(context, 1, 1, (byte) 0);
            qb4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = nwb.Bk;
            canvas.drawColor(vo2.f(0.5f, nwb.w0(i, iwbVar), nwb.w0(nwb.h5, iwbVar)));
            qb4Var.setBackgroundBitmap(createBitmap);
            jw4 jw4Var = qb4Var.b;
            jw4Var.z = i;
            jw4Var.A = nwb.Ak;
            jw4Var.b();
            addView(qb4Var, k1f.e(160, 160, 1));
            qb4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(bm.o());
            js8.x(textView2, nwb.G6, iwbVar, null, 2131743838);
            textView2.setGravity(17);
            addView(textView2, k1f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            js8.x(textView3, nwb.z6, iwbVar, null, 2131743834);
            textView3.setGravity(17);
            addView(textView3, k1f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = bm.Q;
            this.a.getHitRect(rect);
            RectF rectF = bm.P;
            rectF.set(rect);
            rectF.inset(-bm.M(5.0f), -bm.M(5.0f));
            r65 r65Var = this.b;
            r65Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(bm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, r65Var.c);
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
