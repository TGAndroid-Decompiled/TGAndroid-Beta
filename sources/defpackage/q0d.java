package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class q0d extends TextView {
    public final roc a;
    public final l95 b;

    public q0d(Context context, l95 l95Var) {
        super(context);
        this.b = l95Var;
        this.a = new roc(this, (byte) 25);
    }

    public final void a() {
        String M0;
        roc rocVar = this.a;
        removeCallbacks(rocVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = hi6.a0(null, null, 2131742490, l95.a(k));
        } else {
            M0 = hi6.M0(2131742489, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(rocVar, 1000L);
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
