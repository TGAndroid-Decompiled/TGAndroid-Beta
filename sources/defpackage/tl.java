package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class tl extends ClickableSpan {
    public final int a;
    public final int b;
    public final f6c c;
    public final Runnable d;

    public tl(int i, int i2, f6c f6cVar, Runnable runnable) {
        this.a = i;
        this.b = i2;
        this.c = f6cVar;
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
            textPaint.setColor(j6c.u0(i2, this.c));
        }
        if (i == 2) {
            textPaint.setTypeface(cm.o());
        }
    }
}
