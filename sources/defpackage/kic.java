package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class kic extends URLSpan {
    public final xwb a;

    public kic(String str, xwb xwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = xwbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        xwb xwbVar = this.a;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
