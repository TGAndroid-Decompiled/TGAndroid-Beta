package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class mic extends URLSpan {
    public final zwb a;

    public mic(String str, zwb zwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = zwbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        zwb zwbVar = this.a;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
