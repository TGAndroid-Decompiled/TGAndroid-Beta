package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class my8 extends URLSpan {
    public final String a;
    public final vy8 b;

    public my8(vy8 vy8Var, String str, String str2) {
        super(str);
        this.b = vy8Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        q11.u(this.b.f.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
