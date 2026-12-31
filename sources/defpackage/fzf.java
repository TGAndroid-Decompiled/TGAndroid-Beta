package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class fzf extends TextView {
    public final tof a;
    public final h85 b;

    public fzf(Context context, h85 h85Var) {
        super(context);
        this.b = h85Var;
        this.a = new tof(this, (byte) 18);
    }

    public final void a() {
        String M0;
        tof tofVar = this.a;
        removeCallbacks(tofVar);
        int o = this.b.o();
        if (o > 0) {
            M0 = rf6.a0(null, null, 2131742342, h85.c(o));
        } else {
            M0 = rf6.M0(2131742341, null);
        }
        setText(M0);
        if (o > 0 && isAttachedToWindow()) {
            postDelayed(tofVar, 1000L);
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
