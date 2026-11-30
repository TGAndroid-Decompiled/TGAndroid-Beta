package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class b1b extends ClickableSpan {
    public final nx0[] a;
    public final Context b;
    public final boolean c;

    public b1b(nx0[] nx0VarArr, Context context, boolean z) {
        this.a = nx0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744576;
        } else {
            i = 2131744573;
        }
        n01.u(this.b, sc6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
