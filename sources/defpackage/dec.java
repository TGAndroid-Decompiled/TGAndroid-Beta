package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class dec extends URLSpan {
    public final osb a;

    public dec(String str, osb osbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = osbVar;
    }

    @Override
    public final void onClick(View view) {
        k11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        osb osbVar = this.a;
        if (osbVar != null) {
            osbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
