package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class v89 extends URLSpan {
    public final String a;
    public final e99 b;

    public v89(e99 e99Var, String str, String str2) {
        super(str);
        this.b = e99Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        m31.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
