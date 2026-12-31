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
public final class i51 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i51(bb4 bb4Var, Context context) {
        super(context);
        this.e = bb4Var;
        g65 g65Var = new g65();
        this.d = g65Var;
        boolean z = bb4Var.f;
        wue wueVar = bb4Var.a;
        if (!z) {
            this.b = pm.M(150.0f);
            wf0 wf0Var = new wf0(context);
            this.c = wf0Var;
            wf0Var.setRoundRadius((int) (pm.M(65.0f) / 2.0f));
            addView(wf0Var, g2i.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            s8d f = zhf.h(zhf.w0).f();
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.p(f);
            wf0Var.getImageReceiver().S(f, nd0Var, null);
            TextView textView = new TextView(context);
            os2.t(textView, 1, 20.0f);
            qp8.y(textView, ave.A6, wueVar, null, 2131743218);
            addView(textView, g2i.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            g65Var.m = true;
            g65Var.a = true;
            g65Var.d(ave.v0(null, ave.vk, false), ave.v0(null, ave.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = g65Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(pm.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, g2i.e(-1, 190, 55));
            ya4 ya4Var = new ya4(context, 1, 1, (byte) 0);
            ya4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = ave.vk;
            canvas.drawColor(en2.f(0.5f, ave.u0(i, wueVar), ave.u0(ave.b5, wueVar)));
            ya4Var.setBackgroundBitmap(createBitmap);
            lv4 lv4Var = ya4Var.b;
            lv4Var.z = i;
            lv4Var.A = ave.uk;
            lv4Var.b();
            addView(ya4Var, g2i.e(160, 160, 1));
            ya4Var.m(100L);
            TextView k = dd8.k(context, 1, 20.0f);
            k.setTypeface(pm.o());
            qp8.y(k, ave.A6, wueVar, null, 2131743665);
            k.setGravity(17);
            addView(k, g2i.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            qp8.y(textView2, ave.t6, wueVar, null, 2131743661);
            textView2.setGravity(17);
            addView(textView2, g2i.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                g65 g65Var = (g65) this.d;
                if (!((bb4) this.e).f) {
                    Rect rect = pm.Q;
                    ((wf0) this.c).getHitRect(rect);
                    RectF rectF = pm.P;
                    rectF.set(rect);
                    rectF.inset(-pm.M(5.0f), -pm.M(5.0f));
                    g65Var.c(rectF);
                    for (int i = 0; i < 7; i++) {
                        float f = (i * 51.42857f) - 90.0f;
                        float f2 = f + 5.0f;
                        canvas.drawArc(pm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, g65Var.c);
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
                m51 m51Var = (m51) this.e;
                float f = ((un) this.d).f(false, m51Var.n.getWidth());
                Rect rect = (Rect) this.c;
                float f2 = f / 2.0f;
                rect.set((int) (width - (m51Var.n.getScaleX() * f2)), (int) (((1.0f - m51Var.n.getScaleY()) * m51Var.n.getHeight()) + m51Var.n.getY()), (int) ((m51Var.n.getScaleX() * f2) + width), (int) (m51Var.n.getY() + m51Var.n.getHeight()));
                m51Var.r.setBounds(rect);
                m51Var.r.draw(canvas);
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                m51 m51Var = (m51) this.e;
                m51Var.n.measure(i, i2);
                invalidate();
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.b, pm.M(36.0f) + m51Var.n.getMeasuredHeight()), 1073741824));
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

    public i51(m51 m51Var, Context context) {
        super(context);
        this.e = m51Var;
        this.b = -1;
        this.c = new Rect();
        this.d = new un(220L, this, t43.h);
    }
}
