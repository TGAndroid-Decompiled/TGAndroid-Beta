package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class s89 extends URLSpan {
    public final String a;
    public final b99 b;

    public s89(b99 b99Var, String str, String str2) {
        super(str);
        this.b = b99Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        g31.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
