package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class r6b extends ClickableSpan {
    public final vy0[] a;
    public final Context b;
    public final boolean c;

    public r6b(vy0[] vy0VarArr, Context context, boolean z) {
        this.a = vy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744503;
        } else {
            i = 2131744500;
        }
        v11.u(this.b, jh6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
