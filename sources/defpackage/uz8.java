package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class uz8 extends URLSpan {
    public final String a;
    public final d09 b;

    public uz8(d09 d09Var, String str, String str2) {
        super(str);
        this.b = d09Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        v11.u(this.b.f.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
