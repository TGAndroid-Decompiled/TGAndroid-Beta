package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class cv8 extends URLSpan {
    public final String a;
    public final lv8 b;

    public cv8(lv8 lv8Var, String str, String str2) {
        super(str);
        this.b = lv8Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        n01.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
