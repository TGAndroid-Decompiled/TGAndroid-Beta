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
public final class ma4 extends FrameLayout {
    public final df0 a;
    public final g35 b;
    public final int c;
    public final pa4 d;

    public ma4(pa4 pa4Var, Context context) {
        super(context);
        this.d = pa4Var;
        g35 g35Var = new g35();
        this.b = g35Var;
        boolean z = pa4Var.f;
        wqb wqbVar = pa4Var.a;
        if (!z) {
            this.c = hm.L(150.0f);
            df0 df0Var = new df0(context);
            this.a = df0Var;
            df0Var.setRoundRadius((int) (hm.L(65.0f) / 2.0f));
            addView(df0Var, dve.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = aec.h(aec.t0).f();
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.q(f);
            df0Var.getImageReceiver().U(f, rc0Var, null);
            TextView textView = new TextView(context);
            ht2.t(textView, 1, 20.0f);
            um8.x(textView, brb.G6, wqbVar, null, 2131743428);
            addView(textView, dve.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            g35Var.m = true;
            g35Var.a = true;
            g35Var.d(brb.w0(null, brb.Dk, false), brb.w0(null, brb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = g35Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(hm.N(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, dve.e(-1, 190, 55));
            la4 la4Var = new la4(context, 1, 1, (byte) 0);
            la4Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = brb.Dk;
            canvas.drawColor(co2.f(0.5f, brb.v0(i, wqbVar), brb.v0(brb.h5, wqbVar)));
            la4Var.setBackgroundBitmap(createBitmap);
            au4 au4Var = la4Var.b;
            au4Var.z = i;
            au4Var.A = brb.Ck;
            au4Var.b();
            addView(la4Var, dve.e(160, 160, 1));
            la4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(hm.o());
            um8.x(textView2, brb.G6, wqbVar, null, 2131743873);
            textView2.setGravity(17);
            addView(textView2, dve.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            um8.x(textView3, brb.z6, wqbVar, null, 2131743869);
            textView3.setGravity(17);
            addView(textView3, dve.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = hm.Q;
            this.a.getHitRect(rect);
            RectF rectF = hm.P;
            rectF.set(rect);
            rectF.inset(-hm.L(5.0f), -hm.L(5.0f));
            g35 g35Var = this.b;
            g35Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(hm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, g35Var.c);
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
