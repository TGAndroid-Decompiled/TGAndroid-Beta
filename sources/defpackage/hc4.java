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
public final class hc4 extends FrameLayout {
    public final mf0 a;
    public final k75 b;
    public final int c;
    public final kc4 d;

    public hc4(kc4 kc4Var, Context context) {
        super(context);
        this.d = kc4Var;
        k75 k75Var = new k75();
        this.b = k75Var;
        boolean z = kc4Var.f;
        ayb aybVar = kc4Var.a;
        if (!z) {
            this.c = bm.M(150.0f);
            mf0 mf0Var = new mf0(context);
            this.a = mf0Var;
            mf0Var.setRoundRadius((int) (bm.M(65.0f) / 2.0f));
            addView(mf0Var, j3f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = glc.h(glc.t0).f();
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.q(f);
            mf0Var.getImageReceiver().U(f, ad0Var, null);
            TextView textView = new TextView(context);
            zu2.r(textView, 1, 20.0f);
            dt8.y(textView, eyb.A6, aybVar, null, 2131743363);
            addView(textView, j3f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            k75Var.m = true;
            k75Var.a = true;
            k75Var.d(eyb.v0(null, eyb.vk, false), eyb.v0(null, eyb.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = k75Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(bm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, j3f.e(-1, 190, 55));
            gc4 gc4Var = new gc4(context, 1, 1, (byte) 0);
            gc4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = eyb.vk;
            canvas.drawColor(hp2.f(0.5f, eyb.u0(i, aybVar), eyb.u0(eyb.b5, aybVar)));
            gc4Var.setBackgroundBitmap(createBitmap);
            xw4 xw4Var = gc4Var.b;
            xw4Var.z = i;
            xw4Var.A = eyb.uk;
            xw4Var.b();
            addView(gc4Var, j3f.e(160, 160, 1));
            gc4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(bm.o());
            dt8.y(textView2, eyb.A6, aybVar, null, 2131743808);
            textView2.setGravity(17);
            addView(textView2, j3f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            dt8.y(textView3, eyb.t6, aybVar, null, 2131743804);
            textView3.setGravity(17);
            addView(textView3, j3f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            k75 k75Var = this.b;
            k75Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(bm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, k75Var.c);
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
