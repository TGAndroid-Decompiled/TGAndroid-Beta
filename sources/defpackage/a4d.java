package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class a4d extends TextView {
    public final hsc a;
    public final u95 b;

    public a4d(Context context, u95 u95Var) {
        super(context);
        this.b = u95Var;
        this.a = new hsc(this, (byte) 25);
    }

    public final void a() {
        String M0;
        hsc hscVar = this.a;
        removeCallbacks(hscVar);
        int n = this.b.n();
        if (n > 0) {
            M0 = wi6.a0(null, null, 2131742407, u95.c(n));
        } else {
            M0 = wi6.M0(2131742406, null);
        }
        setText(M0);
        if (n > 0 && isAttachedToWindow()) {
            postDelayed(hscVar, 1000L);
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
