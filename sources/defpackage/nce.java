package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class nce extends URLSpan {
    public final gqd a;

    public nce(String str, gqd gqdVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = gqdVar;
    }

    @Override
    public final void onClick(View view) {
        g31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        gqd gqdVar = this.a;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
