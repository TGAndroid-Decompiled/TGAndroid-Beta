package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ssa extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public ssa() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void a(Canvas canvas, Layout layout) {
        CharSequence text;
        int lineStart;
        int lineEnd;
        Layout layout2 = layout;
        if (layout2 != null && (text = layout2.getText()) != null && (text instanceof Spanned)) {
            Spanned spanned = (Spanned) text;
            ssa[] ssaVarArr = (ssa[]) spanned.getSpans(0, spanned.length(), ssa.class);
            if (ssaVarArr != null && ssaVarArr.length != 0) {
                int i = 0;
                while (i < ssaVarArr.length) {
                    ssa ssaVar = ssaVarArr[i];
                    int spanStart = spanned.getSpanStart(ssaVar);
                    int spanEnd = spanned.getSpanEnd(ssaVar);
                    int lineForOffset = layout2.getLineForOffset(spanStart);
                    int lineForOffset2 = layout2.getLineForOffset(spanEnd);
                    int i2 = lineForOffset;
                    while (i2 <= lineForOffset2) {
                        float lineBottom = layout2.getLineBottom(i2) - hm.L(1.0f);
                        if (i2 == lineForOffset) {
                            lineStart = spanStart;
                        } else {
                            lineStart = layout2.getLineStart(i2);
                        }
                        float primaryHorizontal = layout2.getPrimaryHorizontal(lineStart);
                        if (i2 == lineForOffset2) {
                            lineEnd = spanEnd;
                        } else {
                            lineEnd = layout2.getLineEnd(i2) - 1;
                        }
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(lineEnd);
                        ssaVar.getClass();
                        float L = hm.L(1.33f);
                        float L2 = hm.L(10.0f);
                        float L3 = hm.L(2.0f);
                        Paint paint = ssaVar.a;
                        Spanned spanned2 = spanned;
                        ssa[] ssaVarArr2 = ssaVarArr;
                        int i3 = i;
                        paint.setColor(brb.w0(null, brb.Fi, false));
                        paint.setStrokeWidth(L);
                        ssaVar.b.rewind();
                        ssaVar.b.moveTo(primaryHorizontal, lineBottom);
                        float f = primaryHorizontal;
                        while (f < primaryHorizontal2) {
                            ssaVar.b.quadTo((L2 / 4.0f) + f, lineBottom - L3, (L2 / 2.0f) + f, lineBottom);
                            f += L2;
                            ssaVar.b.quadTo(ow6.d(L2, 3.0f, 4.0f, f), lineBottom + L3, f, lineBottom);
                            spanStart = spanStart;
                            spanEnd = spanEnd;
                        }
                        int i4 = spanStart;
                        int i5 = spanEnd;
                        if (f > primaryHorizontal2) {
                            canvas.save();
                            float f2 = L / 2.0f;
                            canvas.clipRect(primaryHorizontal - f2, (lineBottom - L3) - f2, primaryHorizontal2 + f2, lineBottom + L3 + f2);
                            canvas.drawPath(ssaVar.b, paint);
                            canvas.restore();
                        } else {
                            canvas.drawPath(ssaVar.b, paint);
                        }
                        i2++;
                        layout2 = layout;
                        spanned = spanned2;
                        ssaVarArr = ssaVarArr2;
                        i = i3;
                        spanStart = i4;
                        spanEnd = i5;
                    }
                    i++;
                    layout2 = layout;
                }
            }
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
    }
}
