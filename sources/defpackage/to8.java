package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class to8 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public to8(vo8 vo8Var, Context context) {
        super(context);
        this.f = vo8Var;
        View xf0Var = new xf0(context);
        this.b = xf0Var;
        addView(xf0Var, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230870);
        addView(linearLayout, zdf.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView m = wz8.m(linearLayout, textView, zdf.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setSingleLine(true);
        m.setEllipsize(truncateAt);
        m.setMaxLines(1);
        m.setGravity(80);
        linearLayout.addView(m, zdf.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(j6c.K0(false));
        addView(view, zdf.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = cm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = cm.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = cm.O(1.0f);
                float O2 = cm.O(0.33f);
                f9c f9cVar = (f9c) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, lq2.o(-16777216, (int) (f9cVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                v8c v8cVar = f9cVar.C0;
                xpa xpaVar = (xpa) this.b;
                j6c.G1(this, v8cVar, xpaVar);
                canvas.drawRoundRect(rectF, M, M, xpaVar.b(f9cVar.W1.getAlpha(), 1));
                if (f9cVar.R1) {
                    float f = f9cVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(lq2.o(-16777216, (int) (f * 255.0f * f9cVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (f9cVar.W1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF, M, M, paint2);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                Paint paint = ((vo8) this.f).e;
                xf0 xf0Var = (xf0) this.b;
                if (!xf0Var.getImageReceiver().D() || xf0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(j6c.v0(null, j6c.R9, false));
                    canvas.drawRect(0.0f, 0.0f, xf0Var.getMeasuredWidth(), xf0Var.getMeasuredHeight(), paint);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ((View) this.e).drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public to8(f9c f9cVar, Activity activity) {
        super(activity);
        this.f = f9cVar;
        this.b = new xpa(f9cVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
