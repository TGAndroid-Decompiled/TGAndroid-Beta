package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class r6b extends ClickableSpan {
    public final dz0[] a;
    public final Context b;
    public final boolean c;

    public r6b(dz0[] dz0VarArr, Context context, boolean z) {
        this.a = dz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744380;
        } else {
            i = 2131744377;
        }
        e21.u(this.b, ki6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
