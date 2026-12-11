package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class igc extends URLSpan {
    public final bvb a;

    public igc(String str, bvb bvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = bvbVar;
    }

    @Override
    public final void onClick(View view) {
        v11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        bvb bvbVar = this.a;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
