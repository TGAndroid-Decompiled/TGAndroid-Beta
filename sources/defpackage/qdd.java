package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class qdd extends TextView {
    public final g8d a;
    public final lf5 b;

    public qdd(Context context, lf5 lf5Var) {
        super(context);
        this.b = lf5Var;
        this.a = new g8d(this, (byte) 9);
    }

    public final void a() {
        String M0;
        g8d g8dVar = this.a;
        removeCallbacks(g8dVar);
        int n = this.b.n();
        if (n > 0) {
            M0 = xo6.a0(null, null, 2131742376, lf5.c(n));
        } else {
            M0 = xo6.M0(2131742375, null);
        }
        setText(M0);
        if (n > 0 && isAttachedToWindow()) {
            postDelayed(g8dVar, 1000L);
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
