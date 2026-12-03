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
    public final af0 a;
    public final x45 b;
    public final int c;
    public final mb4 d;

    public jb4(mb4 mb4Var, Context context) {
        super(context);
        this.d = mb4Var;
        x45 x45Var = new x45();
        this.b = x45Var;
        boolean z = mb4Var.f;
        rtb rtbVar = mb4Var.a;
        if (!z) {
            this.c = ol.M(150.0f);
            af0 af0Var = new af0(context);
            this.a = af0Var;
            af0Var.setRoundRadius((int) (ol.M(65.0f) / 2.0f));
            addView(af0Var, sye.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = xgc.h(xgc.t0).f();
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.q(f);
            af0Var.getImageReceiver().U(f, oc0Var, null);
            TextView textView = new TextView(context);
            wt2.t(textView, 1, 20.0f);
            np8.x(textView, wtb.G6, rtbVar, null, 2131743446);
            addView(textView, sye.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            x45Var.m = true;
            x45Var.a = true;
            x45Var.d(wtb.w0(null, wtb.Dk, false), wtb.w0(null, wtb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = x45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(ol.O(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, sye.e(-1, 190, 55));
            ib4 ib4Var = new ib4(context, 1, 1, (byte) 0);
            ib4Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = wtb.Dk;
            canvas.drawColor(lo2.f(0.5f, wtb.v0(i, rtbVar), wtb.v0(wtb.h5, rtbVar)));
            ib4Var.setBackgroundBitmap(createBitmap);
            pv4 pv4Var = ib4Var.b;
            pv4Var.z = i;
            pv4Var.A = wtb.Ck;
            pv4Var.b();
            addView(ib4Var, sye.e(160, 160, 1));
            ib4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(ol.o());
            np8.x(textView2, wtb.G6, rtbVar, null, 2131743891);
            textView2.setGravity(17);
            addView(textView2, sye.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            np8.x(textView3, wtb.z6, rtbVar, null, 2131743887);
            textView3.setGravity(17);
            addView(textView3, sye.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            x45 x45Var = this.b;
            x45Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(ol.P, f2, ((51.42857f + f) - 5.0f) - f2, false, x45Var.c);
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
