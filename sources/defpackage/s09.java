package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class s09 extends URLSpan {
    public final String a;
    public final b19 b;

    public s09(b19 b19Var, String str, String str2) {
        super(str);
        this.b = b19Var;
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
