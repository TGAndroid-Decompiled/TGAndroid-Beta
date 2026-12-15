package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class m09 extends URLSpan {
    public final String a;
    public final v09 b;

    public m09(v09 v09Var, String str, String str2) {
        super(str);
        this.b = v09Var;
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
