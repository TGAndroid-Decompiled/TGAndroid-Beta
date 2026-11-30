package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class huc extends TextView {
    public final zoc a;
    public final h55 b;

    public huc(Context context, h55 h55Var) {
        super(context);
        this.b = h55Var;
        this.a = new zoc(this, (byte) 10);
    }

    public final void a() {
        String M0;
        zoc zocVar = this.a;
        removeCallbacks(zocVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = xd6.a0(null, null, 2131742583, h55.a(k));
        } else {
            M0 = xd6.M0(2131742582, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(zocVar, 1000L);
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
