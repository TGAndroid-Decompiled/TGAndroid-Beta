package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class edc extends URLSpan {
    public final rrb a;

    public edc(String str, rrb rrbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = rrbVar;
    }

    @Override
    public final void onClick(View view) {
        y01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        rrb rrbVar = this.a;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
