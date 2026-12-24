package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class jtc extends URLSpan {
    public final c7c a;

    public jtc(String str, c7c c7cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = c7cVar;
    }

    @Override
    public final void onClick(View view) {
        m31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        c7c c7cVar = this.a;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
