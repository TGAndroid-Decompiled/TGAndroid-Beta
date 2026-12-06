package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class agc extends URLSpan {
    public final jub a;

    public agc(String str, jub jubVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = jubVar;
    }

    @Override
    public final void onClick(View view) {
        q11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        jub jubVar = this.a;
        if (jubVar != null) {
            jubVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
