package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class u0d extends TextView {
    public final tlc a;
    public final o95 b;

    public u0d(Context context, o95 o95Var) {
        super(context);
        this.b = o95Var;
        this.a = new tlc(this, (byte) 26);
    }

    public final void a() {
        String M0;
        tlc tlcVar = this.a;
        removeCallbacks(tlcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ki6.a0(null, null, 2131742490, o95.a(k));
        } else {
            M0 = ki6.M0(2131742489, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(tlcVar, 1000L);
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
