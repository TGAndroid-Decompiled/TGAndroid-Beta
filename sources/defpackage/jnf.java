package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class jnf extends TextView {
    public final ehf a;
    public final za5 b;

    public jnf(Context context, za5 za5Var) {
        super(context);
        this.b = za5Var;
        this.a = new ehf(this, (byte) 13);
    }

    public final void a() {
        String M0;
        ehf ehfVar = this.a;
        removeCallbacks(ehfVar);
        int o = this.b.o();
        if (o > 0) {
            M0 = ki6.a0(null, null, 2131742379, za5.c(o));
        } else {
            M0 = ki6.M0(2131742378, null);
        }
        setText(M0);
        if (o > 0 && isAttachedToWindow()) {
            postDelayed(ehfVar, 1000L);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.a);
        super.onDetachedFromWindow();
    }
}
