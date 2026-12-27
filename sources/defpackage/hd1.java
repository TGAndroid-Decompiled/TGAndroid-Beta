package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
public final class hd1 extends TextView {
    public fj6 a;
    public qj6 b;
    public final mj6 c;
    public final Paint d;

    public hd1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new mj6(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fj6 fj6Var = this.a;
        if (fj6Var != null) {
            canvas.drawPath(fj6Var, this.d);
        }
        if (this.c.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        super.onMeasure(i, i2);
        if (getText() instanceof Spanned) {
            Spanned spanned = (Spanned) getText();
            pce[] pceVarArr = (pce[]) spanned.getSpans(0, spanned.length(), pce.class);
            if (pceVarArr != null && pceVarArr.length > 0) {
                fj6 fj6Var = new fj6(true);
                this.a = fj6Var;
                fj6Var.n = false;
                for (int i5 = 0; i5 < pceVarArr.length; i5++) {
                    int spanStart = spanned.getSpanStart(pceVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(pceVarArr[i5]);
                    this.a.d(getLayout(), spanStart, 0.0f);
                    if (getText() != null) {
                        i3 = getPaint().baselineShift;
                    } else {
                        i3 = 0;
                    }
                    fj6 fj6Var2 = this.a;
                    if (i3 != 0) {
                        if (i3 > 0) {
                            f = 5.0f;
                        } else {
                            f = -2.0f;
                        }
                        i4 = an.M(f) + i3;
                    } else {
                        i4 = 0;
                    }
                    fj6Var2.o = i4;
                    getLayout().getSelectionPath(spanStart, spanEnd, this.a);
                }
                this.a.n = true;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Layout layout = getLayout();
        int x = (int) (motionEvent.getX() - 0.0f);
        int y = (int) (motionEvent.getY() - 0.0f);
        int action = motionEvent.getAction();
        mj6 mj6Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    mj6Var.e(true);
                    if (motionEvent.getAction() == 0) {
                        qj6 qj6Var = new qj6(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                        this.b = qj6Var;
                        qj6Var.d(771751935);
                        mj6Var.a(this.b, null);
                        int spanStart = spannable.getSpanStart(this.b.i);
                        int spanEnd = spannable.getSpanEnd(this.b.i);
                        fj6 b = this.b.b();
                        b.d(layout, spanStart, 0.0f);
                        layout.getSelectionPath(spanStart, spanEnd, b);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        qj6 qj6Var2 = this.b;
                        if (qj6Var2 != null) {
                            CharacterStyle characterStyle = qj6Var2.i;
                            ClickableSpan clickableSpan = clickableSpanArr[0];
                            if (characterStyle == clickableSpan) {
                                clickableSpan.onClick(this);
                            }
                        }
                        this.b = null;
                    }
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            mj6Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
