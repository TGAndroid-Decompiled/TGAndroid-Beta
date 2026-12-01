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
public final class qa4 extends FrameLayout {
    public final ne0 a;
    public final e45 b;
    public final int c;
    public final ta4 d;

    public qa4(ta4 ta4Var, Context context) {
        super(context);
        this.d = ta4Var;
        e45 e45Var = new e45();
        this.b = e45Var;
        boolean z = ta4Var.f;
        ysb ysbVar = ta4Var.a;
        if (!z) {
            this.c = gl.M(150.0f);
            ne0 ne0Var = new ne0(context);
            this.a = ne0Var;
            ne0Var.setRoundRadius((int) (gl.M(65.0f) / 2.0f));
            addView(ne0Var, uxe.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = bgc.h(bgc.t0).f();
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.q(f);
            ne0Var.getImageReceiver().U(f, bc0Var, null);
            TextView textView = new TextView(context);
            et2.s(textView, 1, 20.0f);
            yo8.x(textView, ctb.G6, ysbVar, null, 2131743452);
            addView(textView, uxe.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            e45Var.m = true;
            e45Var.a = true;
            e45Var.d(ctb.w0(null, ctb.Dk, false), ctb.w0(null, ctb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = e45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(gl.O(3.3f));
        } else if (z) {
            ub ubVar = new ub(context, (byte) 2);
            addView(ubVar, uxe.e(-1, 190, 55));
            pa4 pa4Var = new pa4(context, 1, 1, (byte) 0);
            pa4Var.setStarParticlesView(ubVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = ctb.Dk;
            canvas.drawColor(yn2.f(0.5f, ctb.v0(i, ysbVar), ctb.v0(ctb.h5, ysbVar)));
            pa4Var.setBackgroundBitmap(createBitmap);
            xu4 xu4Var = pa4Var.b;
            xu4Var.z = i;
            xu4Var.A = ctb.Ck;
            xu4Var.b();
            addView(pa4Var, uxe.e(160, 160, 1));
            pa4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(gl.o());
            yo8.x(textView2, ctb.G6, ysbVar, null, 2131743897);
            textView2.setGravity(17);
            addView(textView2, uxe.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            yo8.x(textView3, ctb.z6, ysbVar, null, 2131743893);
            textView3.setGravity(17);
            addView(textView3, uxe.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = gl.Q;
            this.a.getHitRect(rect);
            RectF rectF = gl.P;
            rectF.set(rect);
            rectF.inset(-gl.M(5.0f), -gl.M(5.0f));
            e45 e45Var = this.b;
            e45Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(gl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, e45Var.c);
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
