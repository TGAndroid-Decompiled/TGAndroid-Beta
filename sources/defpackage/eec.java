package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class eec extends URLSpan {
    public final psb a;

    public eec(String str, psb psbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = psbVar;
    }

    @Override
    public final void onClick(View view) {
        k11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        psb psbVar = this.a;
        if (psbVar != null) {
            psbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
