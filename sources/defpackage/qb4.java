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
public final class qb4 extends FrameLayout {
    public final lf0 a;
    public final r65 b;
    public final int c;
    public final tb4 d;

    public qb4(tb4 tb4Var, Context context) {
        super(context);
        this.d = tb4Var;
        r65 r65Var = new r65();
        this.b = r65Var;
        boolean z = tb4Var.f;
        ewb ewbVar = tb4Var.a;
        if (!z) {
            this.c = am.M(150.0f);
            lf0 lf0Var = new lf0(context);
            this.a = lf0Var;
            lf0Var.setRoundRadius((int) (am.M(65.0f) / 2.0f));
            addView(lf0Var, b1f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = djc.h(djc.t0).f();
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.q(f);
            lf0Var.getImageReceiver().U(f, zc0Var, null);
            TextView textView = new TextView(context);
            ku2.s(textView, 1, 20.0f);
            zr8.x(textView, jwb.G6, ewbVar, null, 2131743379);
            addView(textView, b1f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            r65Var.m = true;
            r65Var.a = true;
            r65Var.d(jwb.x0(null, jwb.Bk, false), jwb.x0(null, jwb.Ak, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = r65Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(am.O(3.3f));
        } else if (z) {
            xb xbVar = new xb(context, (byte) 2);
            addView(xbVar, b1f.e(-1, 190, 55));
            pb4 pb4Var = new pb4(context, 1, 1, (byte) 0);
            pb4Var.setStarParticlesView(xbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = jwb.Bk;
            canvas.drawColor(vo2.f(0.5f, jwb.w0(i, ewbVar), jwb.w0(jwb.h5, ewbVar)));
            pb4Var.setBackgroundBitmap(createBitmap);
            hw4 hw4Var = pb4Var.b;
            hw4Var.z = i;
            hw4Var.A = jwb.Ak;
            hw4Var.b();
            addView(pb4Var, b1f.e(160, 160, 1));
            pb4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(am.o());
            zr8.x(textView2, jwb.G6, ewbVar, null, 2131743824);
            textView2.setGravity(17);
            addView(textView2, b1f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            zr8.x(textView3, jwb.z6, ewbVar, null, 2131743820);
            textView3.setGravity(17);
            addView(textView3, b1f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = am.Q;
            this.a.getHitRect(rect);
            RectF rectF = am.P;
            rectF.set(rect);
            rectF.inset(-am.M(5.0f), -am.M(5.0f));
            r65 r65Var = this.b;
            r65Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(am.P, f2, ((51.42857f + f) - 5.0f) - f2, false, r65Var.c);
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
