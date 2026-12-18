package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class dbd extends TextView {
    public final m6d a;
    public final ce5 b;

    public dbd(Context context, ce5 ce5Var) {
        super(context);
        this.b = ce5Var;
        this.a = new m6d(this, (byte) 7);
    }

    public final void a() {
        String M0;
        m6d m6dVar = this.a;
        removeCallbacks(m6dVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = on6.a0(null, null, 2131742452, ce5.a(k));
        } else {
            M0 = on6.M0(2131742451, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(m6dVar, 1000L);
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
