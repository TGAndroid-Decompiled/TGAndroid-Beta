package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class h1b extends ClickableSpan {
    public final my0[] a;
    public final Context b;
    public final boolean c;

    public h1b(my0[] my0VarArr, Context context, boolean z) {
        this.a = my0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744552;
        } else {
            i = 2131744549;
        }
        m11.u(this.b, nd6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
