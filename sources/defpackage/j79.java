package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class j79 extends URLSpan {
    public final String a;
    public final s79 b;

    public j79(s79 s79Var, String str, String str2) {
        super(str);
        this.b = s79Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        l21.u(this.b.f.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
