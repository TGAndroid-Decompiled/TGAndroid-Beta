package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class q19 extends URLSpan {
    public final String a;
    public final z19 b;

    public q19(z19 z19Var, String str, String str2) {
        super(str);
        this.b = z19Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        f21.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
