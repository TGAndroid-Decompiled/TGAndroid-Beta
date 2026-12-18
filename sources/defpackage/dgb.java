package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class dgb extends ClickableSpan {
    public final jz0[] a;
    public final Context b;
    public final boolean c;

    public dgb(jz0[] jz0VarArr, Context context, boolean z) {
        this.a = jz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744451;
        } else {
            i = 2131744448;
        }
        l21.u(this.b, on6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
