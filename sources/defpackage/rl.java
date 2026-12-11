package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class rl extends ClickableSpan {
    public final int a;
    public final int b;
    public final ewb c;
    public final Runnable d;

    public rl(int i, int i2, ewb ewbVar, Runnable runnable) {
        this.a = i;
        this.b = i2;
        this.c = ewbVar;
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
            textPaint.setColor(jwb.w0(i2, this.c));
        }
        if (i == 2) {
            textPaint.setTypeface(am.o());
        }
    }
}
