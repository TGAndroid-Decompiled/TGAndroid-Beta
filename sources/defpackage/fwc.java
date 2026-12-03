package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class fwc extends TextView {
    public final hqc a;
    public final y65 b;

    public fwc(Context context, y65 y65Var) {
        super(context);
        this.b = y65Var;
        this.a = new hqc(this, (byte) 12);
    }

    public final void a() {
        String M0;
        hqc hqcVar = this.a;
        removeCallbacks(hqcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = of6.a0(null, null, 2131742577, y65.a(k));
        } else {
            M0 = of6.M0(2131742576, null);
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
