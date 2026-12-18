package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class brc extends URLSpan {
    public final a5c a;

    public brc(String str, a5c a5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = a5cVar;
    }

    @Override
    public final void onClick(View view) {
        l21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        a5c a5cVar = this.a;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
