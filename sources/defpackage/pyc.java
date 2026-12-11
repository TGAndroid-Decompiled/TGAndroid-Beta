package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class pyc extends TextView {
    public final jnc a;
    public final s85 b;

    public pyc(Context context, s85 s85Var) {
        super(context);
        this.b = s85Var;
        this.a = new jnc(this, (byte) 22);
    }

    public final void a() {
        String M0;
        jnc jncVar = this.a;
        removeCallbacks(jncVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = jh6.a0(null, null, 2131742510, s85.a(k));
        } else {
            M0 = jh6.M0(2131742509, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(jncVar, 1000L);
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
