package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class eyc extends TextView {
    public final unc a;
    public final o75 b;

    public eyc(Context context, o75 o75Var) {
        super(context);
        this.b = o75Var;
        this.a = new unc(this, (byte) 18);
    }

    public final void a() {
        String M0;
        unc uncVar = this.a;
        removeCallbacks(uncVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = fg6.a0(null, null, 2131742533, o75.a(k));
        } else {
            M0 = fg6.M0(2131742532, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(uncVar, 1000L);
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
