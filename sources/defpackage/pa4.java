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
public final class pa4 extends FrameLayout {
    public final ne0 a;
    public final d45 b;
    public final int c;
    public final sa4 d;

    public pa4(sa4 sa4Var, Context context) {
        super(context);
        this.d = sa4Var;
        d45 d45Var = new d45();
        this.b = d45Var;
        boolean z = sa4Var.f;
        vsb vsbVar = sa4Var.a;
        if (!z) {
            this.c = gl.M(150.0f);
            ne0 ne0Var = new ne0(context);
            this.a = ne0Var;
            ne0Var.setRoundRadius((int) (gl.M(65.0f) / 2.0f));
            addView(ne0Var, rxe.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = yfc.h(yfc.t0).f();
            bc0 bc0Var = new bc0((vsb) null);
            bc0Var.q(f);
            ne0Var.getImageReceiver().U(f, bc0Var, null);
            TextView textView = new TextView(context);
            et2.s(textView, 1, 20.0f);
            vo8.x(textView, zsb.G6, vsbVar, null, 2131743452);
            addView(textView, rxe.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            d45Var.m = true;
            d45Var.a = true;
            d45Var.d(zsb.w0(null, zsb.Dk, false), zsb.w0(null, zsb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = d45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(gl.O(3.3f));
        } else if (z) {
            ub ubVar = new ub(context, (byte) 2);
            addView(ubVar, rxe.e(-1, 190, 55));
            oa4 oa4Var = new oa4(context, 1, 1, (byte) 0);
            oa4Var.setStarParticlesView(ubVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = zsb.Dk;
            canvas.drawColor(yn2.f(0.5f, zsb.v0(i, vsbVar), zsb.v0(zsb.h5, vsbVar)));
            oa4Var.setBackgroundBitmap(createBitmap);
            wu4 wu4Var = oa4Var.b;
            wu4Var.z = i;
            wu4Var.A = zsb.Ck;
            wu4Var.b();
            addView(oa4Var, rxe.e(160, 160, 1));
            oa4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(gl.o());
            vo8.x(textView2, zsb.G6, vsbVar, null, 2131743897);
            textView2.setGravity(17);
            addView(textView2, rxe.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            vo8.x(textView3, zsb.z6, vsbVar, null, 2131743893);
            textView3.setGravity(17);
            addView(textView3, rxe.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            d45 d45Var = this.b;
            d45Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(gl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, d45Var.c);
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
