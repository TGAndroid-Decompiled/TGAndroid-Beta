package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class cff extends URLSpan {
    public final qte a;

    public cff(String str, qte qteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = qteVar;
    }

    @Override
    public final void onClick(View view) {
        j4h.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        qte qteVar = this.a;
        if (qteVar != null) {
            qteVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
