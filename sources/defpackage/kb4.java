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
    public final bf0 a;
    public final z45 b;
    public final int c;
    public final nb4 d;

    public kb4(nb4 nb4Var, Context context) {
        super(context);
        this.d = nb4Var;
        z45 z45Var = new z45();
        this.b = z45Var;
        boolean z = nb4Var.f;
        stb stbVar = nb4Var.a;
        if (!z) {
            this.c = pl.M(150.0f);
            bf0 bf0Var = new bf0(context);
            this.a = bf0Var;
            bf0Var.setRoundRadius((int) (pl.M(65.0f) / 2.0f));
            addView(bf0Var, sye.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = ygc.h(ygc.t0).f();
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.q(f);
            bf0Var.getImageReceiver().U(f, pc0Var, null);
            TextView textView = new TextView(context);
            zt2.s(textView, 1, 20.0f);
            op8.x(textView, wtb.G6, stbVar, null, 2131743444);
            addView(textView, sye.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            z45Var.m = true;
            z45Var.a = true;
            z45Var.d(wtb.w0(null, wtb.Dk, false), wtb.w0(null, wtb.Ck, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = z45Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(pl.O(3.3f));
        } else if (z) {
            vb vbVar = new vb(context, (byte) 2);
            addView(vbVar, sye.e(-1, 190, 55));
            jb4 jb4Var = new jb4(context, 1, 1, (byte) 0);
            jb4Var.setStarParticlesView(vbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = wtb.Dk;
            canvas.drawColor(mo2.f(0.5f, wtb.v0(i, stbVar), wtb.v0(wtb.h5, stbVar)));
            jb4Var.setBackgroundBitmap(createBitmap);
            rv4 rv4Var = jb4Var.b;
            rv4Var.z = i;
            rv4Var.A = wtb.Ck;
            rv4Var.b();
            addView(jb4Var, sye.e(160, 160, 1));
            jb4Var.m(100L);
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 20.0f);
            textView2.setTypeface(pl.o());
            op8.x(textView2, wtb.G6, stbVar, null, 2131743889);
            textView2.setGravity(17);
            addView(textView2, sye.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            op8.x(textView3, wtb.z6, stbVar, null, 2131743885);
            textView3.setGravity(17);
            addView(textView3, sye.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            z45 z45Var = this.b;
            z45Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(pl.P, f2, ((51.42857f + f) - 5.0f) - f2, false, z45Var.c);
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
