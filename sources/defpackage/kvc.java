package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class kvc extends TextView {
    public final kpc a;
    public final f65 b;

    public kvc(Context context, f65 f65Var) {
        super(context);
        this.b = f65Var;
        this.a = new kpc(this, (byte) 12);
    }

    public final void a() {
        String M0;
        kpc kpcVar = this.a;
        removeCallbacks(kpcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ve6.a0(null, null, 2131742583, f65.a(k));
        } else {
            M0 = ve6.M0(2131742582, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(kpcVar, 1000L);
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
