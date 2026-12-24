package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class n1b extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public n1b() {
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
            n1b[] n1bVarArr = (n1b[]) spanned.getSpans(0, spanned.length(), n1b.class);
            if (n1bVarArr != null && n1bVarArr.length != 0) {
                int i = 0;
                while (i < n1bVarArr.length) {
                    n1b n1bVar = n1bVarArr[i];
                    int spanStart = spanned.getSpanStart(n1bVar);
                    int spanEnd = spanned.getSpanEnd(n1bVar);
                    int lineForOffset = layout2.getLineForOffset(spanStart);
                    int lineForOffset2 = layout2.getLineForOffset(spanEnd);
                    int i2 = lineForOffset;
                    while (i2 <= lineForOffset2) {
                        float lineBottom = layout2.getLineBottom(i2) - bm.M(1.0f);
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
                        n1bVar.getClass();
                        float M = bm.M(1.33f);
                        float M2 = bm.M(10.0f);
                        float M3 = bm.M(2.0f);
                        Paint paint = n1bVar.a;
                        Spanned spanned2 = spanned;
                        n1b[] n1bVarArr2 = n1bVarArr;
                        int i3 = i;
                        paint.setColor(p0c.v0(null, p0c.xi, false));
                        paint.setStrokeWidth(M);
                        n1bVar.b.rewind();
                        n1bVar.b.moveTo(primaryHorizontal, lineBottom);
                        float f = primaryHorizontal;
                        while (f < primaryHorizontal2) {
                            n1bVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                            f += M2;
                            n1bVar.b.quadTo(ho4.A(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                            spanStart = spanStart;
                            spanEnd = spanEnd;
                        }
                        int i4 = spanStart;
                        int i5 = spanEnd;
                        if (f > primaryHorizontal2) {
                            canvas.save();
                            float f2 = M / 2.0f;
                            canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                            canvas.drawPath(n1bVar.b, paint);
                            canvas.restore();
                        } else {
                            canvas.drawPath(n1bVar.b, paint);
                        }
                        i2++;
                        layout2 = layout;
                        spanned = spanned2;
                        n1bVarArr = n1bVarArr2;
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
