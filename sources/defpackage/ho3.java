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
public final class ho3 extends FrameLayout {
    public final TextView a;
    public final wm b;
    public final Drawable c;
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public long h;

    public ho3(Context context, jn3 jn3Var, int i, int i2, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.d = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 19.0f);
        textView.setGravity(17);
        addView(textView, dve.d(28, 28.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        long j = jn3Var.b;
        if (j != 0) {
            this.b = wm.m(i2, j, null, 2);
        } else if (jn3Var.f != 0) {
            Drawable mutate = context.getResources().getDrawable(jn3Var.f).mutate();
            this.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.F8, false), PorterDuff.Mode.SRC_IN));
        } else if (jn3Var.d) {
            id idVar = new id(context);
            this.c = idVar;
            idVar.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = new TextView(context);
        this.a = textView2;
        textView2.setText(jn3Var.a());
        textView2.setTextSize(1, 16.0f);
        textView2.setTextColor(i);
        textView2.setSingleLine(true);
        textView2.setGravity(16);
        addView(textView2, dve.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.N(1.75f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float min;
        super.dispatchDraw(canvas);
        float height = getHeight() / 2.0f;
        wm wmVar = this.b;
        if (wmVar != null) {
            int L = hm.L(24.0f);
            int L2 = hm.L(16.0f);
            nm nmVar = wmVar.k;
            if (nmVar != null && nmVar.C() && this.h == 0) {
                this.h = SystemClock.uptimeMillis();
            }
            if (this.h == 0) {
                min = 0.0f;
            } else {
                min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - this.h)) / 260.0f);
            }
            float f = min;
            if (f < 1.0f) {
                int p1 = brb.p1((1.0f - f) * 0.08f, this.a.getCurrentTextColor());
                Paint paint = this.f;
                paint.setColor(p1);
                canvas.drawRoundRect(hm.L(1.0f) + L2, height - hm.L(11.0f), (L2 + L) - hm.L(1.0f), height + hm.L(11.0f), hm.L(7.0f), hm.L(7.0f), paint);
                invalidate();
            }
            wmVar.setAlpha((int) (f * 255.0f));
            float f2 = L / 2.0f;
            wmVar.setBounds(L2, (int) (height - f2), L + L2, (int) (f2 + height));
            wmVar.draw(canvas);
        } else {
            Drawable drawable = this.c;
            if (drawable != null) {
                int L3 = hm.L(24.0f);
                int L4 = hm.L(16.0f);
                float f3 = L3 / 2.0f;
                drawable.setBounds(L4, (int) (height - f3), L3 + L4, (int) (f3 + height));
                drawable.draw(canvas);
            }
        }
        if (this.d) {
            float width = getWidth() - hm.L(26.0f);
            Paint paint2 = this.e;
            canvas.drawLine(width - hm.L(5.0f), height, width - hm.L(1.5f), height + hm.L(3.5f), paint2);
            canvas.drawLine(width - hm.L(1.5f), height + hm.L(3.5f), width + hm.L(5.5f), height - hm.L(4.0f), paint2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wm wmVar = this.b;
        if (wmVar != null) {
            wmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wm wmVar = this.b;
        if (wmVar != null) {
            wmVar.o(this);
        }
    }
}
