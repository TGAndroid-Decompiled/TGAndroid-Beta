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
public final class qe8 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qe8(se8 se8Var, Context context) {
        super(context);
        this.f = se8Var;
        View wf0Var = new wf0(context);
        this.b = wf0Var;
        addView(wf0Var, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(2131230871);
        addView(linearLayout, g2i.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView l = dd8.l(linearLayout, textView, g2i.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setMaxLines(1);
        l.setGravity(80);
        linearLayout.addView(l, g2i.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(ave.L0(false));
        addView(view, g2i.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = pm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = pm.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = pm.O(1.0f);
                float O2 = pm.O(0.33f);
                kxe kxeVar = (kxe) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, en2.p(-16777216, (int) (kxeVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                exe exeVar = kxeVar.C0;
                qca qcaVar = (qca) this.b;
                ave.H1(this, exeVar, qcaVar);
                canvas.drawRoundRect(rectF, M, M, qcaVar.b(kxeVar.W1.getAlpha(), 1));
                if (kxeVar.R1) {
                    float f = kxeVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(en2.p(-16777216, (int) (f * 255.0f * kxeVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (kxeVar.W1.getAlpha() * 30.0f));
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
                Paint paint = ((se8) this.f).e;
                wf0 wf0Var = (wf0) this.b;
                if (!wf0Var.getImageReceiver().D() || wf0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(ave.v0(null, ave.R9, false));
                    canvas.drawRect(0.0f, 0.0f, wf0Var.getMeasuredWidth(), wf0Var.getMeasuredHeight(), paint);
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

    public qe8(kxe kxeVar, Activity activity) {
        super(activity);
        this.f = kxeVar;
        this.b = new qca(kxeVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
