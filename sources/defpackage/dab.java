package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class dab extends ClickableSpan {
    public final ry0[] a;
    public final Context b;
    public final boolean c;

    public dab(ry0[] ry0VarArr, Context context, boolean z) {
        this.a = ry0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744408;
        } else {
            i = 2131744405;
        }
        s11.u(this.b, wi6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
