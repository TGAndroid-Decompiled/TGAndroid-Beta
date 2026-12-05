package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class tfc extends URLSpan {
    public final cub a;

    public tfc(String str, cub cubVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = cubVar;
    }

    @Override
    public final void onClick(View view) {
        l11.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        cub cubVar = this.a;
        if (cubVar != null) {
            cubVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
