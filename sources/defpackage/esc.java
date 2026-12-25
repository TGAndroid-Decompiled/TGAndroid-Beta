package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class esc extends URLSpan {
    public final v5c a;
    public boolean b;

    public esc(String str, v5c v5cVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = v5cVar;
    }

    @Override
    public final void onClick(View view) {
        if (this.b && (view.getContext() instanceof LaunchActivity)) {
            ((LaunchActivity) view.getContext()).a1 = true;
        }
        k31.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        v5c v5cVar = this.a;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
            if (textPaint.linkColor == color) {
                z = true;
            } else {
                z = false;
            }
            textPaint.setUnderlineText(z);
        }
    }
}
