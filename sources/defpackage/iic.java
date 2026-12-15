package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class iic extends URLSpan {
    public final vwb a;

    public iic(String str, vwb vwbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = vwbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        vwb vwbVar = this.a;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
