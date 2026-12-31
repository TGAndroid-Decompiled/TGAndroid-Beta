package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class naf extends ClickableSpan {
    public static final int c = 0;
    public final CharacterStyle a;
    public final paf b;

    public naf(paf pafVar, CharacterStyle characterStyle) {
        this.b = pafVar;
        this.a = characterStyle;
    }

    @Override
    public final void onClick(View view) {
        String url;
        CharacterStyle characterStyle = this.a;
        boolean z = characterStyle instanceof dff;
        paf pafVar = this.b;
        if (z) {
            pafVar.B0((dff) characterStyle);
        } else if (pafVar.L1 != null && ((characterStyle instanceof tq4) || ((url = ((URLSpan) characterStyle).getURL()) != null && (url.startsWith("tel:") || url.startsWith("card:") || url.startsWith("tonaddress:"))))) {
            faf fafVar = pafVar.V1;
            if (fafVar == null) {
                e eVar = pafVar.L1;
                fafVar = new faf(pafVar, eVar, eVar.getResourceProvider(), new i9b(pafVar, (byte) 16));
                pafVar.V1 = fafVar;
            }
            fafVar.z(pafVar.y1, pafVar.X1, pafVar.Y1, characterStyle);
        } else {
            pafVar.K0((URLSpan) characterStyle, view);
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        CharacterStyle characterStyle = this.a;
        if (characterStyle instanceof dff) {
            return;
        }
        int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
        characterStyle.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(ave.u0(ave.Rc, this.b.K0));
        textPaint.setAlpha(min);
    }
}
