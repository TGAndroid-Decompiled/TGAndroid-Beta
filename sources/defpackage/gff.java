package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class gff extends URLSpan {
    public final qte a;
    public boolean b;

    public gff(String str, qte qteVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = qteVar;
    }

    @Override
    public final void onClick(View view) {
        if (this.b && (view.getContext() instanceof LaunchActivity)) {
            ((LaunchActivity) view.getContext()).a1 = true;
        }
        j4h.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        qte qteVar = this.a;
        if (qteVar != null) {
            qteVar.a(textPaint);
            if (textPaint.linkColor == color) {
                z = true;
            } else {
                z = false;
            }
            textPaint.setUnderlineText(z);
        }
    }
}
