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
public final class la1 extends TextView {
    public l86 a;
    public w86 b;
    public final s86 c;
    public final Paint d;

    public la1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new s86(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        l86 l86Var = this.a;
        if (l86Var != null) {
            canvas.drawPath(l86Var, this.d);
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
            ecc[] eccVarArr = (ecc[]) spanned.getSpans(0, spanned.length(), ecc.class);
            if (eccVarArr != null && eccVarArr.length > 0) {
                l86 l86Var = new l86(true);
                this.a = l86Var;
                l86Var.n = false;
                for (int i5 = 0; i5 < eccVarArr.length; i5++) {
                    int spanStart = spanned.getSpanStart(eccVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(eccVarArr[i5]);
                    this.a.d(getLayout(), spanStart, 0.0f);
                    if (getText() != null) {
                        i3 = getPaint().baselineShift;
                    } else {
                        i3 = 0;
                    }
                    l86 l86Var2 = this.a;
                    if (i3 != 0) {
                        if (i3 > 0) {
                            f = 5.0f;
                        } else {
                            f = -2.0f;
                        }
                        i4 = hl.M(f) + i3;
                    } else {
                        i4 = 0;
                    }
                    l86Var2.o = i4;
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
        s86 s86Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    s86Var.e(true);
                    if (motionEvent.getAction() == 0) {
                        w86 w86Var = new w86(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                        this.b = w86Var;
                        w86Var.d(771751935);
                        s86Var.a(this.b, null);
                        int spanStart = spannable.getSpanStart(this.b.i);
                        int spanEnd = spannable.getSpanEnd(this.b.i);
                        l86 b = this.b.b();
                        b.d(layout, spanStart, 0.0f);
                        layout.getSelectionPath(spanStart, spanEnd, b);
                        return true;
                    }
                    if (motionEvent.getAction() == 1) {
                        w86 w86Var2 = this.b;
                        if (w86Var2 != null) {
                            CharacterStyle characterStyle = w86Var2.i;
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
            s86Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
