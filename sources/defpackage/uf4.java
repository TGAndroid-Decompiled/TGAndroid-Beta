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
public final class uf4 extends FrameLayout {
    public final xf0 a;
    public final ac5 b;
    public final int c;
    public final xf4 d;

    public uf4(xf4 xf4Var, Context context) {
        super(context);
        this.d = xf4Var;
        ac5 ac5Var = new ac5();
        this.b = ac5Var;
        boolean z = xf4Var.f;
        f6c f6cVar = xf4Var.a;
        if (!z) {
            this.c = cm.M(150.0f);
            xf0 xf0Var = new xf0(context);
            this.a = xf0Var;
            xf0Var.setRoundRadius((int) (cm.M(65.0f) / 2.0f));
            addView(xf0Var, zdf.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = ztc.h(ztc.w0).f();
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.q(f);
            xf0Var.getImageReceiver().T(f, ld0Var, null);
            TextView textView = new TextView(context);
            xv2.t(textView, 1, 20.0f);
            wz8.y(textView, j6c.A6, f6cVar, null, 2131743327);
            addView(textView, zdf.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            ac5Var.m = true;
            ac5Var.a = true;
            ac5Var.d(j6c.v0(null, j6c.vk, false), j6c.v0(null, j6c.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = ac5Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(cm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, zdf.e(-1, 190, 55));
            tf4 tf4Var = new tf4(context, 1, 1, (byte) 0);
            tf4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = j6c.vk;
            canvas.drawColor(lq2.f(0.5f, j6c.u0(i, f6cVar), j6c.u0(j6c.b5, f6cVar)));
            tf4Var.setBackgroundBitmap(createBitmap);
            b15 b15Var = tf4Var.b;
            b15Var.z = i;
            b15Var.A = j6c.uk;
            b15Var.b();
            addView(tf4Var, zdf.e(160, 160, 1));
            tf4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(cm.o());
            wz8.y(textView2, j6c.A6, f6cVar, null, 2131743772);
            textView2.setGravity(17);
            addView(textView2, zdf.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            wz8.y(textView3, j6c.t6, f6cVar, null, 2131743768);
            textView3.setGravity(17);
            addView(textView3, zdf.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = cm.Q;
            this.a.getHitRect(rect);
            RectF rectF = cm.P;
            rectF.set(rect);
            rectF.inset(-cm.M(5.0f), -cm.M(5.0f));
            ac5 ac5Var = this.b;
            ac5Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(cm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, ac5Var.c);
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
