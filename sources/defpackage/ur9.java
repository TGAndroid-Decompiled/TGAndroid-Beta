package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ur9 extends ReplacementSpan {
    public final TL_iv.textButton a;
    public ys9 b;
    public View c;
    public int d = wkc.t0;
    public rxb e;

    public ur9(TL_iv.textButton textbutton) {
        this.a = textbutton;
    }

    public static boolean c(TL_keyboard.InlineButtonType inlineButtonType) {
        if (!(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) && !(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) && !(inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile)) {
            return false;
        }
        return true;
    }

    public final void a(int i, rxb rxbVar, View view) {
        View view2;
        ys9 ys9Var = this.b;
        if (ys9Var != null && (view2 = this.c) != null) {
            ys9Var.h = null;
            ys9Var.a.a.h(view2);
        }
        this.c = view;
        this.d = i;
        this.e = rxbVar;
        this.b = null;
        b();
    }

    public final ys9 b() {
        if (this.b == null) {
            int i = this.d;
            int M = bm.M(240.0f);
            ys9 ys9Var = new ys9(new zt9(i, M, this.e), M, this.a, Boolean.FALSE);
            this.b = ys9Var;
            View view = this.c;
            if (view != null) {
                ys9Var.h = view;
                ys9Var.a.a(view);
            }
        }
        return this.b;
    }

    public final void d(Editable editable) {
        ReplacementSpan[] replacementSpanArr;
        int spanStart = editable.getSpanStart(this);
        int spanEnd = editable.getSpanEnd(this);
        if (spanStart >= 0 && spanEnd > spanStart) {
            for (ReplacementSpan replacementSpan : (ReplacementSpan[]) editable.getSpans(spanStart, spanEnd, ReplacementSpan.class)) {
                if (replacementSpan != this) {
                    int spanStart2 = editable.getSpanStart(replacementSpan);
                    int spanEnd2 = editable.getSpanEnd(replacementSpan);
                    if (spanStart2 < spanEnd && spanEnd2 > spanStart) {
                        editable.removeSpan(replacementSpan);
                    }
                }
            }
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        b().draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b().getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
