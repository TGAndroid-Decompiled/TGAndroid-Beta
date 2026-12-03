package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class f4b extends ClickableSpan {
    public final ly0[] a;
    public final Context b;
    public final boolean c;

    public f4b(ly0[] ly0VarArr, Context context, boolean z) {
        this.a = ly0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744568;
        } else {
            i = 2131744565;
        }
        l11.u(this.b, qf6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
