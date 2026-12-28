package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class f3f extends URLSpan {
    public final she a;

    public f3f(String str, she sheVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = sheVar;
    }

    @Override
    public final void onClick(View view) {
        e21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        she sheVar = this.a;
        if (sheVar != null) {
            sheVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
