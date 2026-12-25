package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class chb extends ClickableSpan {
    public final h01[] a;
    public final Context b;
    public final boolean c;

    public chb(h01[] h01VarArr, Context context, boolean z) {
        this.a = h01VarArr;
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
        k31.u(this.b, uo6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
