package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class ccc extends URLSpan {
    public final pqb a;

    public ccc(String str, pqb pqbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = pqbVar;
    }

    @Override
    public final void onClick(View view) {
        n01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        pqb pqbVar = this.a;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
