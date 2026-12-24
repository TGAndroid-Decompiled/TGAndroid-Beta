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
public final class ec4 extends FrameLayout {
    public final mf0 a;
    public final u75 b;
    public final int c;
    public final hc4 d;

    public ec4(hc4 hc4Var, Context context) {
        super(context);
        this.d = hc4Var;
        u75 u75Var = new u75();
        this.b = u75Var;
        boolean z = hc4Var.f;
        k0c k0cVar = hc4Var.a;
        if (!z) {
            this.c = bm.M(150.0f);
            mf0 mf0Var = new mf0(context);
            this.a = mf0Var;
            mf0Var.setRoundRadius((int) (bm.M(65.0f) / 2.0f));
            addView(mf0Var, o6f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = znc.h(znc.t0).f();
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.q(f);
            mf0Var.getImageReceiver().S(f, ad0Var, null);
            TextView textView = new TextView(context);
            xu2.r(textView, 1, 20.0f);
            vu8.y(textView, p0c.A6, k0cVar, null, 2131743282);
            addView(textView, o6f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            u75Var.m = true;
            u75Var.a = true;
            u75Var.d(p0c.v0(null, p0c.vk, false), p0c.v0(null, p0c.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = u75Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(bm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, o6f.e(-1, 190, 55));
            dc4 dc4Var = new dc4(context, 1, 1, (byte) 0);
            dc4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = p0c.vk;
            canvas.drawColor(fp2.f(0.5f, p0c.u0(i, k0cVar), p0c.u0(p0c.b5, k0cVar)));
            dc4Var.setBackgroundBitmap(createBitmap);
            ex4 ex4Var = dc4Var.b;
            ex4Var.z = i;
            ex4Var.A = p0c.uk;
            ex4Var.b();
            addView(dc4Var, o6f.e(160, 160, 1));
            dc4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(bm.o());
            vu8.y(textView2, p0c.A6, k0cVar, null, 2131743729);
            textView2.setGravity(17);
            addView(textView2, o6f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            vu8.y(textView3, p0c.t6, k0cVar, null, 2131743725);
            textView3.setGravity(17);
            addView(textView3, o6f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            u75 u75Var = this.b;
            u75Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(bm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, u75Var.c);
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
