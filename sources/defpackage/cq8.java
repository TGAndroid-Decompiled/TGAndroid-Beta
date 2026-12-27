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
public final class cq8 extends FrameLayout {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cq8(eq8 eq8Var, Context context) {
        super(context);
        this.f = eq8Var;
        View vg0Var = new vg0(context);
        this.b = vg0Var;
        addView(vg0Var, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230871);
        addView(linearLayout, tzg.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView l = de9.l(linearLayout, textView, tzg.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setMaxLines(1);
        l.setGravity(80);
        linearLayout.addView(l, tzg.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(ord.L0(false));
        addView(view, tzg.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = an.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = an.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = an.O(1.0f);
                float O2 = an.O(0.33f);
                jud judVar = (jud) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, gr2.p(-16777216, (int) (judVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                ztd ztdVar = judVar.C0;
                gra graVar = (gra) this.b;
                ord.H1(this, ztdVar, graVar);
                canvas.drawRoundRect(rectF, M, M, graVar.b(judVar.W1.getAlpha(), 1));
                if (judVar.R1) {
                    float f = judVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(gr2.p(-16777216, (int) (f * 255.0f * judVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (judVar.W1.getAlpha() * 30.0f));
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
                Paint paint = ((eq8) this.f).e;
                vg0 vg0Var = (vg0) this.b;
                if (!vg0Var.getImageReceiver().D() || vg0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(ord.v0(null, ord.R9, false));
                    canvas.drawRect(0.0f, 0.0f, vg0Var.getMeasuredWidth(), vg0Var.getMeasuredHeight(), paint);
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

    public cq8(jud judVar, Activity activity) {
        super(activity);
        this.f = judVar;
        this.b = new gra(judVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
