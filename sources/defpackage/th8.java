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
public final class th8 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public th8(vh8 vh8Var, Context context) {
        super(context);
        this.f = vh8Var;
        View cg0Var = new cg0(context);
        this.b = cg0Var;
        addView(cg0Var, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230871);
        addView(linearLayout, nqh.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView l = g59.l(linearLayout, textView, nqh.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setMaxLines(1);
        l.setGravity(80);
        linearLayout.addView(l, nqh.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(aje.L0(false));
        addView(view, nqh.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = nm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = nm.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = nm.O(1.0f);
                float O2 = nm.O(0.33f);
                ple pleVar = (ple) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, ro2.p(-16777216, (int) (pleVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                gle gleVar = pleVar.C0;
                dha dhaVar = (dha) this.b;
                aje.H1(this, gleVar, dhaVar);
                canvas.drawRoundRect(rectF, M, M, dhaVar.b(pleVar.W1.getAlpha(), 1));
                if (pleVar.R1) {
                    float f = pleVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(ro2.p(-16777216, (int) (f * 255.0f * pleVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (pleVar.W1.getAlpha() * 30.0f));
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
                Paint paint = ((vh8) this.f).e;
                cg0 cg0Var = (cg0) this.b;
                if (!cg0Var.getImageReceiver().D() || cg0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(aje.v0(null, aje.R9, false));
                    canvas.drawRect(0.0f, 0.0f, cg0Var.getMeasuredWidth(), cg0Var.getMeasuredHeight(), paint);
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

    public th8(ple pleVar, Activity activity) {
        super(activity);
        this.f = pleVar;
        this.b = new dha(pleVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
