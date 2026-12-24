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
public final class hq8 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hq8(jq8 jq8Var, Context context) {
        super(context);
        this.f = jq8Var;
        View yg0Var = new yg0(context);
        this.b = yg0Var;
        addView(yg0Var, mgf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230871);
        addView(linearLayout, mgf.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView l = dg9.l(linearLayout, textView, mgf.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setMaxLines(1);
        l.setGravity(80);
        linearLayout.addView(l, mgf.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(l8c.L0(false));
        addView(view, mgf.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = cn.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = cn.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = cn.O(1.0f);
                float O2 = cn.O(0.33f);
                hbc hbcVar = (hbc) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, or2.p(-16777216, (int) (hbcVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                xac xacVar = hbcVar.C0;
                ora oraVar = (ora) this.b;
                l8c.H1(this, xacVar, oraVar);
                canvas.drawRoundRect(rectF, M, M, oraVar.b(hbcVar.W1.getAlpha(), 1));
                if (hbcVar.R1) {
                    float f = hbcVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(or2.p(-16777216, (int) (f * 255.0f * hbcVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (hbcVar.W1.getAlpha() * 30.0f));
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
                Paint paint = ((jq8) this.f).e;
                yg0 yg0Var = (yg0) this.b;
                if (!yg0Var.getImageReceiver().D() || yg0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(l8c.v0(null, l8c.R9, false));
                    canvas.drawRect(0.0f, 0.0f, yg0Var.getMeasuredWidth(), yg0Var.getMeasuredHeight(), paint);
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

    public hq8(hbc hbcVar, Activity activity) {
        super(activity);
        this.f = hbcVar;
        this.b = new ora(hbcVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
