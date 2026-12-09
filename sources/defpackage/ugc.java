package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class ugc extends URLSpan {
    public final fvb a;

    public ugc(String str, fvb fvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = fvbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        fvb fvbVar = this.a;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
