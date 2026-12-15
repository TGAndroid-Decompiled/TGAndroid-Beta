package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class s0d extends TextView {
    public final toc a;
    public final m95 b;

    public s0d(Context context, m95 m95Var) {
        super(context);
        this.b = m95Var;
        this.a = new toc(this, (byte) 25);
    }

    public final void a() {
        String M0;
        toc tocVar = this.a;
        removeCallbacks(tocVar);
        int k = this.b.k();
        if (k > 0) {
            M0 = ii6.a0(null, null, 2131742490, m95.a(k));
        } else {
            M0 = ii6.M0(2131742489, null);
        }
        setText(M0);
        if (k > 0 && isAttachedToWindow()) {
            postDelayed(tocVar, 1000L);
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
