package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class e29 extends URLSpan {
    public final String a;
    public final n29 b;

    public e29(n29 n29Var, String str, String str2) {
        super(str);
        this.b = n29Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        s11.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
