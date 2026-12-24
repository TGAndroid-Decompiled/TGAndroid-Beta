package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class bib extends ClickableSpan {
    public final i01[] a;
    public final Context b;
    public final boolean c;

    public bib(i01[] i01VarArr, Context context, boolean z) {
        this.a = i01VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744377;
        } else {
            i = 2131744374;
        }
        m31.u(this.b, xo6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
