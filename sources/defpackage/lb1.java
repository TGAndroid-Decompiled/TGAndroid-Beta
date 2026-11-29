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
public final class lb1 extends TextView {
    public d86 a;
    public o86 b;
    public final k86 c;
    public final Paint d;

    public lb1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new k86(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d86 d86Var = this.a;
        if (d86Var != null) {
            canvas.drawPath(d86Var, this.d);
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
            ibc[] ibcVarArr = (ibc[]) spanned.getSpans(0, spanned.length(), ibc.class);
            if (ibcVarArr != null && ibcVarArr.length > 0) {
                d86 d86Var = new d86(true);
                this.a = d86Var;
                d86Var.n = false;
                for (int i5 = 0; i5 < ibcVarArr.length; i5++) {
                    int spanStart = spanned.getSpanStart(ibcVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(ibcVarArr[i5]);
                    this.a.d(getLayout(), spanStart, 0.0f);
                    if (getText() != null) {
                        i3 = getPaint().baselineShift;
                    } else {
                        i3 = 0;
                    }
                    d86 d86Var2 = this.a;
                    if (i3 != 0) {
                        if (i3 > 0) {
                            f = 5.0f;
                        } else {
                            f = -2.0f;
                        }
                        i4 = hm.L(f) + i3;
                    } else {
                        i4 = 0;
                    }
                    d86Var2.o = i4;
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
        k86 k86Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    k86Var.e(true);
                    if (motionEvent.getAction() == 0) {
                        o86 o86Var = new o86(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                        this.b = o86Var;
                        o86Var.d(771751935);
                        k86Var.a(this.b, null);
                        int spanStart = spannable.getSpanStart(this.b.i);
                        int spanEnd = spannable.getSpanEnd(this.b.i);
                        d86 b = this.b.b();
                        b.d(layout, spanStart, 0.0f);
                        layout.getSelectionPath(spanStart, spanEnd, b);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        o86 o86Var2 = this.b;
                        if (o86Var2 != null) {
                            CharacterStyle characterStyle = o86Var2.i;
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
            k86Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
