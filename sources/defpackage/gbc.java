package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class gbc extends URLSpan {
    public final spb a;

    public gbc(String str, spb spbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = spbVar;
    }

    @Override
    public final void onClick(View view) {
        m11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        spb spbVar = this.a;
        if (spbVar != null) {
            spbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
