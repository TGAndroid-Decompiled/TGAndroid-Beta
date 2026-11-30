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
public final class u94 extends FrameLayout {
    public final de0 a;
    public final g35 b;
    public final int c;
    public final x94 d;

    public u94(x94 x94Var, Context context) {
        super(context);
        this.d = x94Var;
        g35 g35Var = new g35();
        this.b = g35Var;
        boolean z = x94Var.f;
        trb trbVar = x94Var.a;
        if (!z) {
            this.c = hl.M(150.0f);
            de0 de0Var = new de0(context);
            this.a = de0Var;
            de0Var.setRoundRadius((int) (hl.M(65.0f) / 2.0f));
            addView(de0Var, rwe.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = wec.h(wec.t0).f();
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.q(f);
            de0Var.getImageReceiver().U(f, rb0Var, null);
            TextView textView = new TextView(context);
            ls2.s(textView, 1, 20.0f);
            tn8.x(textView, xrb.G6, trbVar, null, 2131743452);
            addView(textView, rwe.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            g35Var.m = true;
            g35Var.a = true;
            g35Var.d(xrb.w0(null, xrb.Dk, false), xrb.w0(null, xrb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = g35Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(hl.O(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, rwe.e(-1, 190, 55));
            t94 t94Var = new t94(context, 1, 1, (byte) 0);
            t94Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = xrb.Dk;
            canvas.drawColor(fn2.f(0.5f, xrb.v0(i, trbVar), xrb.v0(xrb.h5, trbVar)));
            t94Var.setBackgroundBitmap(createBitmap);
            au4 au4Var = t94Var.b;
            au4Var.z = i;
            au4Var.A = xrb.Ck;
            au4Var.b();
            addView(t94Var, rwe.e(160, 160, 1));
            t94Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(hl.o());
            tn8.x(textView2, xrb.G6, trbVar, null, 2131743897);
            textView2.setGravity(17);
            addView(textView2, rwe.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            tn8.x(textView3, xrb.z6, trbVar, null, 2131743893);
            textView3.setGravity(17);
            addView(textView3, rwe.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = hl.Q;
            this.a.getHitRect(rect);
            RectF rectF = hl.P;
            rectF.set(rect);
            rectF.inset(-hl.M(5.0f), -hl.M(5.0f));
            g35 g35Var = this.b;
            g35Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(hl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, g35Var.c);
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
