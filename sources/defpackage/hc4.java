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
    public final m75 b;
    public final int c;
    public final kc4 d;

    public hc4(kc4 kc4Var, Context context) {
        super(context);
        this.d = kc4Var;
        m75 m75Var = new m75();
        this.b = m75Var;
        boolean z = kc4Var.f;
        cyb cybVar = kc4Var.a;
        if (!z) {
            this.c = bm.M(150.0f);
            mf0 mf0Var = new mf0(context);
            this.a = mf0Var;
            mf0Var.setRoundRadius((int) (bm.M(65.0f) / 2.0f));
            addView(mf0Var, l3f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = ilc.h(ilc.t0).f();
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.q(f);
            mf0Var.getImageReceiver().U(f, ad0Var, null);
            TextView textView = new TextView(context);
            zu2.r(textView, 1, 20.0f);
            ft8.y(textView, gyb.A6, cybVar, null, 2131743363);
            addView(textView, l3f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            m75Var.m = true;
            m75Var.a = true;
            m75Var.d(gyb.v0(null, gyb.vk, false), gyb.v0(null, gyb.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = m75Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(bm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, l3f.e(-1, 190, 55));
            gc4 gc4Var = new gc4(context, 1, 1, (byte) 0);
            gc4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = gyb.vk;
            canvas.drawColor(hp2.f(0.5f, gyb.u0(i, cybVar), gyb.u0(gyb.b5, cybVar)));
            gc4Var.setBackgroundBitmap(createBitmap);
            zw4 zw4Var = gc4Var.b;
            zw4Var.z = i;
            zw4Var.A = gyb.uk;
            zw4Var.b();
            addView(gc4Var, l3f.e(160, 160, 1));
            gc4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(bm.o());
            ft8.y(textView2, gyb.A6, cybVar, null, 2131743808);
            textView2.setGravity(17);
            addView(textView2, l3f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            ft8.y(textView3, gyb.t6, cybVar, null, 2131743804);
            textView3.setGravity(17);
            addView(textView3, l3f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            m75 m75Var = this.b;
            m75Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(bm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, m75Var.c);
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
