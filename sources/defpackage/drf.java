package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class drf extends TextView {
    public final zff a;
    public final bb5 b;

    public drf(Context context, bb5 bb5Var) {
        super(context);
        this.b = bb5Var;
        this.a = new zff(this, (byte) 21);
    }

    public final void a() {
        String M0;
        zff zffVar = this.a;
        removeCallbacks(zffVar);
        int o = this.b.o();
        if (o > 0) {
            M0 = fj6.a0(null, null, 2131742344, bb5.c(o));
        } else {
            M0 = fj6.M0(2131742343, null);
        }
        setText(M0);
        if (o > 0 && isAttachedToWindow()) {
            postDelayed(zffVar, 1000L);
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
