package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class vhb extends ClickableSpan {
    public final d01[] a;
    public final Context b;
    public final boolean c;

    public vhb(d01[] d01VarArr, Context context, boolean z) {
        this.a = d01VarArr;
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
        g31.u(this.b, qo6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
