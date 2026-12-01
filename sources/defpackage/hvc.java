package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class hvc extends TextView {
    public final gpc a;
    public final e65 b;

    public hvc(Context context, e65 e65Var) {
        super(context);
        this.b = e65Var;
        this.a = new gpc(this, (byte) 13);
    }

    public final void a() {
        String M0;
        gpc gpcVar = this.a;
        removeCallbacks(gpcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ue6.a0(null, null, 2131742583, e65.a(k));
        } else {
            M0 = ue6.M0(2131742582, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(gpcVar, 1000L);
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
