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
public final class t51 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public t51(bd4 bd4Var, Context context) {
        super(context);
        this.e = bd4Var;
        a95 a95Var = new a95();
        this.d = a95Var;
        boolean z = bd4Var.f;
        wie wieVar = bd4Var.a;
        if (!z) {
            this.b = nm.M(150.0f);
            cg0 cg0Var = new cg0(context);
            this.c = cg0Var;
            cg0Var.setRoundRadius((int) (nm.M(65.0f) / 2.0f));
            addView(cg0Var, nqh.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            qzc f = b6f.h(b6f.w0).f();
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.p(f);
            cg0Var.getImageReceiver().S(f, sd0Var, null);
            TextView textView = new TextView(context);
            du2.t(textView, 1, 20.0f);
            vs8.y(textView, aje.A6, wieVar, null, 2131743254);
            addView(textView, nqh.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            a95Var.m = true;
            a95Var.a = true;
            a95Var.d(aje.v0(null, aje.vk, false), aje.v0(null, aje.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = a95Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(nm.O(3.3f));
        } else if (z) {
            wb wbVar = new wb(context, (byte) 2);
            addView(wbVar, nqh.e(-1, 190, 55));
            yc4 yc4Var = new yc4(context, 1, 1, (byte) 0);
            yc4Var.setStarParticlesView(wbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = aje.vk;
            canvas.drawColor(ro2.f(0.5f, aje.u0(i, wieVar), aje.u0(aje.b5, wieVar)));
            yc4Var.setBackgroundBitmap(createBitmap);
            ay4 ay4Var = yc4Var.b;
            ay4Var.z = i;
            ay4Var.A = aje.uk;
            ay4Var.b();
            addView(yc4Var, nqh.e(160, 160, 1));
            yc4Var.m(100L);
            TextView k = g59.k(context, 1, 20.0f);
            k.setTypeface(nm.o());
            vs8.y(k, aje.A6, wieVar, null, 2131743701);
            k.setGravity(17);
            addView(k, nqh.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            vs8.y(textView2, aje.t6, wieVar, null, 2131743697);
            textView2.setGravity(17);
            addView(textView2, nqh.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                a95 a95Var = (a95) this.d;
                if (!((bd4) this.e).f) {
                    Rect rect = nm.Q;
                    ((cg0) this.c).getHitRect(rect);
                    RectF rectF = nm.P;
                    rectF.set(rect);
                    rectF.inset(-nm.M(5.0f), -nm.M(5.0f));
                    a95Var.c(rectF);
                    for (int i = 0; i < 7; i++) {
                        float f = (i * 51.42857f) - 90.0f;
                        float f2 = f + 5.0f;
                        canvas.drawArc(nm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, a95Var.c);
                    }
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                x51 x51Var = (x51) this.e;
                float f = ((sn) this.d).f(false, x51Var.n.getWidth());
                Rect rect = (Rect) this.c;
                float f2 = f / 2.0f;
                rect.set((int) (width - (x51Var.n.getScaleX() * f2)), (int) (((1.0f - x51Var.n.getScaleY()) * x51Var.n.getHeight()) + x51Var.n.getY()), (int) ((x51Var.n.getScaleX() * f2) + width), (int) (x51Var.n.getY() + x51Var.n.getHeight()));
                x51Var.r.setBounds(rect);
                x51Var.r.draw(canvas);
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                x51 x51Var = (x51) this.e;
                x51Var.n.measure(i, i2);
                invalidate();
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.b, nm.M(36.0f) + x51Var.n.getMeasuredHeight()), 1073741824));
                if (this.b < 0) {
                    this.b = getMeasuredHeight();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                if (i3 > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                }
                super.onMeasure(i, i2);
                return;
        }
    }

    public t51(x51 x51Var, Context context) {
        super(context);
        this.e = x51Var;
        this.b = -1;
        this.c = new Rect();
        this.d = new sn(220L, this, h63.h);
    }
}
