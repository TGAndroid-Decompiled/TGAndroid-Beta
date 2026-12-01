package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class hdc extends URLSpan {
    public final urb a;

    public hdc(String str, urb urbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = urbVar;
    }

    @Override
    public final void onClick(View view) {
        y01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        urb urbVar = this.a;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
