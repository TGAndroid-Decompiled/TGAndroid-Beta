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
public final class u51 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u51(cd4 cd4Var, Context context) {
        super(context);
        this.e = cd4Var;
        b95 b95Var = new b95();
        this.d = b95Var;
        boolean z = cd4Var.f;
        ule uleVar = cd4Var.a;
        if (!z) {
            this.b = nm.M(150.0f);
            cg0 cg0Var = new cg0(context);
            this.c = cg0Var;
            cg0Var.setRoundRadius((int) (nm.M(65.0f) / 2.0f));
            addView(cg0Var, euh.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            k2d f = t9f.h(t9f.w0).f();
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.p(f);
            cg0Var.getImageReceiver().S(f, sd0Var, null);
            TextView textView = new TextView(context);
            eu2.t(textView, 1, 20.0f);
            nu8.y(textView, yle.A6, uleVar, null, 2131743220);
            addView(textView, euh.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            b95Var.m = true;
            b95Var.a = true;
            b95Var.d(yle.v0(null, yle.vk, false), yle.v0(null, yle.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = b95Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(nm.O(3.3f));
        } else if (z) {
            wb wbVar = new wb(context, (byte) 2);
            addView(wbVar, euh.e(-1, 190, 55));
            zc4 zc4Var = new zc4(context, 1, 1, (byte) 0);
            zc4Var.setStarParticlesView(wbVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = yle.vk;
            canvas.drawColor(so2.f(0.5f, yle.u0(i, uleVar), yle.u0(yle.b5, uleVar)));
            zc4Var.setBackgroundBitmap(createBitmap);
            by4 by4Var = zc4Var.b;
            by4Var.z = i;
            by4Var.A = yle.uk;
            by4Var.b();
            addView(zc4Var, euh.e(160, 160, 1));
            zc4Var.m(100L);
            TextView k = y69.k(context, 1, 20.0f);
            k.setTypeface(nm.o());
            nu8.y(k, yle.A6, uleVar, null, 2131743667);
            k.setGravity(17);
            addView(k, euh.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            nu8.y(textView2, yle.t6, uleVar, null, 2131743663);
            textView2.setGravity(17);
            addView(textView2, euh.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                b95 b95Var = (b95) this.d;
                if (!((cd4) this.e).f) {
                    Rect rect = nm.Q;
                    ((cg0) this.c).getHitRect(rect);
                    RectF rectF = nm.P;
                    rectF.set(rect);
                    rectF.inset(-nm.M(5.0f), -nm.M(5.0f));
                    b95Var.c(rectF);
                    for (int i = 0; i < 7; i++) {
                        float f = (i * 51.42857f) - 90.0f;
                        float f2 = f + 5.0f;
                        canvas.drawArc(nm.P, f2, ((51.42857f + f) - 5.0f) - f2, false, b95Var.c);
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
                y51 y51Var = (y51) this.e;
                float f = ((sn) this.d).f(false, y51Var.n.getWidth());
                Rect rect = (Rect) this.c;
                float f2 = f / 2.0f;
                rect.set((int) (width - (y51Var.n.getScaleX() * f2)), (int) (((1.0f - y51Var.n.getScaleY()) * y51Var.n.getHeight()) + y51Var.n.getY()), (int) ((y51Var.n.getScaleX() * f2) + width), (int) (y51Var.n.getY() + y51Var.n.getHeight()));
                y51Var.r.setBounds(rect);
                y51Var.r.draw(canvas);
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                y51 y51Var = (y51) this.e;
                y51Var.n.measure(i, i2);
                invalidate();
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.b, nm.M(36.0f) + y51Var.n.getMeasuredHeight()), 1073741824));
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

    public u51(y51 y51Var, Context context) {
        super(context);
        this.e = y51Var;
        this.b = -1;
        this.c = new Rect();
        this.d = new sn(220L, this, i63.h);
    }
}
