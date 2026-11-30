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
public final class s94 extends FrameLayout {
    public final de0 a;
    public final l25 b;
    public final int c;
    public final v94 d;

    public s94(v94 v94Var, Context context) {
        super(context);
        this.d = v94Var;
        l25 l25Var = new l25();
        this.b = l25Var;
        boolean z = v94Var.f;
        kqb kqbVar = v94Var.a;
        if (!z) {
            this.c = gl.M(150.0f);
            de0 de0Var = new de0(context);
            this.a = de0Var;
            de0Var.setRoundRadius((int) (gl.M(65.0f) / 2.0f));
            addView(de0Var, que.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = pdc.h(pdc.t0).f();
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.q(f);
            de0Var.getImageReceiver().U(f, rb0Var, null);
            TextView textView = new TextView(context);
            ks2.t(textView, 1, 20.0f);
            km8.x(textView, pqb.G6, kqbVar, null, 2131743452);
            addView(textView, que.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            l25Var.m = true;
            l25Var.a = true;
            l25Var.d(pqb.w0(null, pqb.Dk, false), pqb.w0(null, pqb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = l25Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(gl.O(3.3f));
        } else if (z) {
            ub ubVar = new ub(context, (byte) 2);
            addView(ubVar, que.e(-1, 190, 55));
            r94 r94Var = new r94(context, 1, 1, (byte) 0);
            r94Var.setStarParticlesView(ubVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = pqb.Dk;
            canvas.drawColor(en2.f(0.5f, pqb.v0(i, kqbVar), pqb.v0(pqb.h5, kqbVar)));
            r94Var.setBackgroundBitmap(createBitmap);
            vt4 vt4Var = r94Var.b;
            vt4Var.z = i;
            vt4Var.A = pqb.Ck;
            vt4Var.b();
            addView(r94Var, que.e(160, 160, 1));
            r94Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(gl.o());
            km8.x(textView2, pqb.G6, kqbVar, null, 2131743897);
            textView2.setGravity(17);
            addView(textView2, que.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            km8.x(textView3, pqb.z6, kqbVar, null, 2131743893);
            textView3.setGravity(17);
            addView(textView3, que.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            l25 l25Var = this.b;
            l25Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(gl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, l25Var.c);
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
