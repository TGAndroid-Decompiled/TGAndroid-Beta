package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class alc extends URLSpan {
    public final gzb a;

    public alc(String str, gzb gzbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = gzbVar;
    }

    @Override
    public final void onClick(View view) {
        s11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        gzb gzbVar = this.a;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
