package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class vac extends URLSpan {
    public final hpb a;

    public vac(String str, hpb hpbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = hpbVar;
    }

    @Override
    public final void onClick(View view) {
        n01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        hpb hpbVar = this.a;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
