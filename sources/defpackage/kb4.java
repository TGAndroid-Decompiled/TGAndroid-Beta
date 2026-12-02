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
public final class kb4 extends FrameLayout {
    public final af0 a;
    public final y45 b;
    public final int c;
    public final nb4 d;

    public kb4(nb4 nb4Var, Context context) {
        super(context);
        this.d = nb4Var;
        y45 y45Var = new y45();
        this.b = y45Var;
        boolean z = nb4Var.f;
        stb stbVar = nb4Var.a;
        if (!z) {
            this.c = ol.M(150.0f);
            af0 af0Var = new af0(context);
            this.a = af0Var;
            af0Var.setRoundRadius((int) (ol.M(65.0f) / 2.0f));
            addView(af0Var, tye.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = ygc.h(ygc.t0).f();
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.q(f);
            af0Var.getImageReceiver().U(f, oc0Var, null);
            TextView textView = new TextView(context);
            wt2.t(textView, 1, 20.0f);
            op8.x(textView, xtb.G6, stbVar, null, 2131743446);
            addView(textView, tye.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            y45Var.m = true;
            y45Var.a = true;
            y45Var.d(xtb.w0(null, xtb.Dk, false), xtb.w0(null, xtb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = y45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(ol.O(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, tye.e(-1, 190, 55));
            jb4 jb4Var = new jb4(context, 1, 1, (byte) 0);
            jb4Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = xtb.Dk;
            canvas.drawColor(lo2.f(0.5f, xtb.v0(i, stbVar), xtb.v0(xtb.h5, stbVar)));
            jb4Var.setBackgroundBitmap(createBitmap);
            qv4 qv4Var = jb4Var.b;
            qv4Var.z = i;
            qv4Var.A = xtb.Ck;
            qv4Var.b();
            addView(jb4Var, tye.e(160, 160, 1));
            jb4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(ol.o());
            op8.x(textView2, xtb.G6, stbVar, null, 2131743891);
            textView2.setGravity(17);
            addView(textView2, tye.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            op8.x(textView3, xtb.z6, stbVar, null, 2131743887);
            textView3.setGravity(17);
            addView(textView3, tye.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = ol.Q;
            this.a.getHitRect(rect);
            RectF rectF = ol.P;
            rectF.set(rect);
            rectF.inset(-ol.M(5.0f), -ol.M(5.0f));
            y45 y45Var = this.b;
            y45Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(ol.P, f2, ((51.42857f + f) - 5.0f) - f2, false, y45Var.c);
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
