package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class fcd extends TextView {
    public final z5d a;
    public final hf5 b;

    public fcd(Context context, hf5 hf5Var) {
        super(context);
        this.b = hf5Var;
        this.a = new z5d(this, (byte) 12);
    }

    public final void a() {
        String M0;
        z5d z5dVar = this.a;
        removeCallbacks(z5dVar);
        int n = this.b.n();
        if (n > 0) {
            M0 = uo6.a0(null, null, 2131742379, hf5.c(n));
        } else {
            M0 = uo6.M0(2131742378, null);
        }
        setText(M0);
        if (n > 0 && isAttachedToWindow()) {
            postDelayed(z5dVar, 1000L);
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
