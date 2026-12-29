package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class k8b extends ClickableSpan {
    public final dz0[] a;
    public final Context b;
    public final boolean c;

    public k8b(dz0[] dz0VarArr, Context context, boolean z) {
        this.a = dz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744347;
        } else {
            i = 2131744344;
        }
        f21.u(this.b, fj6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
