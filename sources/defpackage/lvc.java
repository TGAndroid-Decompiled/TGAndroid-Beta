package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class lvc extends TextView {
    public final lpc a;
    public final e65 b;

    public lvc(Context context, e65 e65Var) {
        super(context);
        this.b = e65Var;
        this.a = new lpc(this, (byte) 14);
    }

    public final void a() {
        String M0;
        lpc lpcVar = this.a;
        removeCallbacks(lpcVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ue6.a0(null, null, 2131742581, e65.a(k));
        } else {
            M0 = ue6.M0(2131742580, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(lpcVar, 1000L);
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
