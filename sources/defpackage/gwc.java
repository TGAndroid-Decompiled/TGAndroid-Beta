package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class gwc extends TextView {
    public final hqc a;
    public final a75 b;

    public gwc(Context context, a75 a75Var) {
        super(context);
        this.b = a75Var;
        this.a = new hqc(this, (byte) 13);
    }

    public final void a() {
        String M0;
        hqc hqcVar = this.a;
        removeCallbacks(hqcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = qf6.a0(null, null, 2131742574, a75.a(k));
        } else {
            M0 = qf6.M0(2131742573, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(hqcVar, 1000L);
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
