package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class f2f extends ClickableSpan {
    public static final int c = 0;
    public final CharacterStyle a;
    public final h2f b;

    public f2f(h2f h2fVar, CharacterStyle characterStyle) {
        this.b = h2fVar;
        this.a = characterStyle;
    }

    @Override
    public final void onClick(View view) {
        String url;
        CharacterStyle characterStyle = this.a;
        boolean z = characterStyle instanceof y6f;
        h2f h2fVar = this.b;
        if (z) {
            h2fVar.C0((y6f) characterStyle);
        } else if (h2fVar.L1 != null && ((characterStyle instanceof ht4) || ((url = ((URLSpan) characterStyle).getURL()) != null && (url.startsWith("tel:") || url.startsWith("card:") || url.startsWith("tonaddress:"))))) {
            v1f v1fVar = h2fVar.V1;
            if (v1fVar == null) {
                e eVar = h2fVar.L1;
                v1fVar = new v1f(h2fVar, eVar, eVar.getResourceProvider(), new tlb(h2fVar, (byte) 15));
                h2fVar.V1 = v1fVar;
            }
            v1fVar.i(h2fVar.y1, h2fVar.X1, h2fVar.Y1, characterStyle);
        } else {
            h2fVar.K0((URLSpan) characterStyle, view);
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        CharacterStyle characterStyle = this.a;
        if (characterStyle instanceof y6f) {
            return;
        }
        int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
        characterStyle.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(yle.u0(yle.Rc, this.b.K0));
        textPaint.setAlpha(min);
    }
}
