package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class asc extends URLSpan {
    public final v5c a;

    public asc(String str, v5c v5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = v5cVar;
    }

    @Override
    public final void onClick(View view) {
        k31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        v5c v5cVar = this.a;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
