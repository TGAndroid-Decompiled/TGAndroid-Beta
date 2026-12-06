package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class a6b extends ClickableSpan {
    public final qy0[] a;
    public final Context b;
    public final boolean c;

    public a6b(qy0[] qy0VarArr, Context context, boolean z) {
        this.a = qy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744526;
        } else {
            i = 2131744523;
        }
        q11.u(this.b, fg6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
