package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class bic extends URLSpan {
    public final owb a;

    public bic(String str, owb owbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = owbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        owb owbVar = this.a;
        if (owbVar != null) {
            owbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
