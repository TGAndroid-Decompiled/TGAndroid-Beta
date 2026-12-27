package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class h00 extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public h00(m00 m00Var, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(m00Var);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        m00 m00Var = (m00) this.a.get();
        if (m00Var != null && !m00Var.Q) {
            if (this.b == m00Var.f0 && m00Var.e0 >= 0) {
                if (i == 0) {
                    m00Var.t();
                } else if ((i == 3 || i == 1) && !m00Var.g0) {
                    c00 c00Var = m00Var.h0;
                    an.r(c00Var);
                    an.i3(c00Var, 2500L);
                }
            }
        }
    }
}
