package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class h0d extends TextView {
    public final koc a;
    public final j95 b;

    public h0d(Context context, j95 j95Var) {
        super(context);
        this.b = j95Var;
        this.a = new koc(this, (byte) 25);
    }

    public final void a() {
        String M0;
        koc kocVar = this.a;
        removeCallbacks(kocVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = fi6.a0(null, null, 2131742490, j95.a(k));
        } else {
            M0 = fi6.M0(2131742489, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(kocVar, 1000L);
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
