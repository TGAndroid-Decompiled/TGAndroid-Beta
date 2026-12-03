package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class fl extends ClickableSpan {
    public final int a;
    public final int b;
    public final rtb c;
    public final Runnable d;

    public fl(int i, int i2, rtb rtbVar, Runnable runnable) {
        this.a = i;
        this.b = i2;
        this.c = rtbVar;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        super.updateDrawState(textPaint);
        int i = this.a;
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
        int i2 = this.b;
        if (i2 >= 0) {
            textPaint.setColor(wtb.v0(i2, this.c));
        }
        if (i == 2) {
            textPaint.setTypeface(ol.o());
        }
    }
}
