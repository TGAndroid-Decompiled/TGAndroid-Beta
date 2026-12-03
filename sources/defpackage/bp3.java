package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bp3 extends FrameLayout {
    public final TextView a;
    public final dm b;
    public final Drawable c;
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public long h;

    public bp3(Context context, zn3 zn3Var, int i, int i2, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.d = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 19.0f);
        textView.setGravity(17);
        addView(textView, sye.d(28, 28.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        long j = zn3Var.b;
        if (j != 0) {
            this.b = dm.m(i2, j, null, 2);
        } else if (zn3Var.f != 0) {
            Drawable mutate = context.getResources().getDrawable(zn3Var.f).mutate();
            this.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.F8, false), PorterDuff.Mode.SRC_IN));
        } else if (zn3Var.d) {
            oc ocVar = new oc(context);
            this.c = ocVar;
            ocVar.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = new TextView(context);
        this.a = textView2;
        textView2.setText(zn3Var.a());
        textView2.setTextSize(1, 16.0f);
        textView2.setTextColor(i);
        textView2.setSingleLine(true);
        textView2.setGravity(16);
        addView(textView2, sye.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.O(1.75f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float min;
        super.dispatchDraw(canvas);
        float height = getHeight() / 2.0f;
        dm dmVar = this.b;
        if (dmVar != null) {
            int M = ol.M(24.0f);
            int M2 = ol.M(16.0f);
            ul ulVar = dmVar.k;
            if (ulVar != null && ulVar.C() && this.h == 0) {
                this.h = SystemClock.uptimeMillis();
            }
            if (this.h == 0) {
                min = 0.0f;
            } else {
                min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.h)) / 260.0f);
            }
            float f = min;
            if (f < 1.0f) {
                int p1 = wtb.p1((1.0f - f) * 0.08f, this.a.getCurrentTextColor());
                Paint paint = this.f;
                paint.setColor(p1);
                canvas.drawRoundRect(ol.M(1.0f) + M2, height - ol.M(11.0f), (M2 + M) - ol.M(1.0f), height + ol.M(11.0f), ol.M(7.0f), ol.M(7.0f), paint);
                invalidate();
            }
            dmVar.setAlpha((int) (f * 255.0f));
            float f2 = M / 2.0f;
            dmVar.setBounds(M2, (int) (height - f2), M + M2, (int) (f2 + height));
            dmVar.draw(canvas);
        } else {
            Drawable drawable = this.c;
            if (drawable != null) {
                int M3 = ol.M(24.0f);
                int M4 = ol.M(16.0f);
                float f3 = M3 / 2.0f;
                drawable.setBounds(M4, (int) (height - f3), M3 + M4, (int) (f3 + height));
                drawable.draw(canvas);
            }
        }
        if (this.d) {
            float width = getWidth() - ol.M(26.0f);
            Paint paint2 = this.e;
            canvas.drawLine(width - ol.M(5.0f), height, width - ol.M(1.5f), height + ol.M(3.5f), paint2);
            canvas.drawLine(width - ol.M(1.5f), height + ol.M(3.5f), width + ol.M(5.5f), height - ol.M(4.0f), paint2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dm dmVar = this.b;
        if (dmVar != null) {
            dmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dm dmVar = this.b;
        if (dmVar != null) {
            dmVar.o(this);
        }
    }
}
