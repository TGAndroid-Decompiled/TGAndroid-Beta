package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class o1b extends ClickableSpan {
    public final sy0[] a;
    public final Context b;
    public final boolean c;

    public o1b(sy0[] sy0VarArr, Context context, boolean z) {
        this.a = sy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744345;
        } else {
            i = 2131744342;
        }
        j4h.u(this.b, rf6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
