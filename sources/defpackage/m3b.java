package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class m3b extends ClickableSpan {
    public final yx0[] a;
    public final Context b;
    public final boolean c;

    public m3b(yx0[] yx0VarArr, Context context, boolean z) {
        this.a = yx0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override
    public final void onClick(View view) {
        int i;
        this.a[0].dismiss();
        if (this.c) {
            i = 2131744571;
        } else {
            i = 2131744568;
        }
        y01.u(this.b, ue6.M0(i, null));
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
