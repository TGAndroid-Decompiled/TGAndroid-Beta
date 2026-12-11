package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class lz8 extends URLSpan {
    public final String a;
    public final uz8 b;

    public lz8(uz8 uz8Var, String str, String str2) {
        super(str);
        this.b = uz8Var;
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
