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
public final class jb4 extends FrameLayout {
    public final bf0 a;
    public final h55 b;
    public final int c;
    public final mb4 d;

    public jb4(mb4 mb4Var, Context context) {
        super(context);
        this.d = mb4Var;
        h55 h55Var = new h55();
        this.b = h55Var;
        boolean z = mb4Var.f;
        hvb hvbVar = mb4Var.a;
        if (!z) {
            this.c = pl.M(150.0f);
            bf0 bf0Var = new bf0(context);
            this.a = bf0Var;
            bf0Var.setRoundRadius((int) (pl.M(65.0f) / 2.0f));
            addView(bf0Var, j0f.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = nic.h(nic.t0).f();
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.q(f);
            bf0Var.getImageReceiver().U(f, pc0Var, null);
            TextView textView = new TextView(context);
            zt2.s(textView, 1, 20.0f);
            xq8.x(textView, lvb.G6, hvbVar, null, 2131743401);
            addView(textView, j0f.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            h55Var.m = true;
            h55Var.a = true;
            h55Var.d(lvb.w0(null, lvb.Dk, false), lvb.w0(null, lvb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = h55Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(pl.O(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, j0f.e(-1, 190, 55));
            ib4 ib4Var = new ib4(context, 1, 1, (byte) 0);
            ib4Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = lvb.Dk;
            canvas.drawColor(mo2.f(0.5f, lvb.v0(i, hvbVar), lvb.v0(lvb.h5, hvbVar)));
            ib4Var.setBackgroundBitmap(createBitmap);
            zv4 zv4Var = ib4Var.b;
            zv4Var.z = i;
            zv4Var.A = lvb.Ck;
            zv4Var.b();
            addView(ib4Var, j0f.e(160, 160, 1));
            ib4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(pl.o());
            xq8.x(textView2, lvb.G6, hvbVar, null, 2131743846);
            textView2.setGravity(17);
            addView(textView2, j0f.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            xq8.x(textView3, lvb.z6, hvbVar, null, 2131743842);
            textView3.setGravity(17);
            addView(textView3, j0f.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = pl.Q;
            this.a.getHitRect(rect);
            RectF rectF = pl.P;
            rectF.set(rect);
            rectF.inset(-pl.M(5.0f), -pl.M(5.0f));
            h55 h55Var = this.b;
            h55Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(pl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, h55Var.c);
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
