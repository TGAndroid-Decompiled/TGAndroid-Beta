package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class gwc extends TextView {
    public final iqc a;
    public final z65 b;

    public gwc(Context context, z65 z65Var) {
        super(context);
        this.b = z65Var;
        this.a = new iqc(this, (byte) 12);
    }

    public final void a() {
        String M0;
        iqc iqcVar = this.a;
        removeCallbacks(iqcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = pf6.a0(null, null, 2131742577, z65.a(k));
        } else {
            M0 = pf6.M0(2131742576, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(iqcVar, 1000L);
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
