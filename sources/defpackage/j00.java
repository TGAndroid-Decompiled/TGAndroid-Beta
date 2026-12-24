package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class j00 extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public j00(o00 o00Var, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(o00Var);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        o00 o00Var = (o00) this.a.get();
        if (o00Var != null && !o00Var.Q) {
            if (this.b == o00Var.f0 && o00Var.e0 >= 0) {
                if (i == 0) {
                    o00Var.t();
                } else if ((i == 3 || i == 1) && !o00Var.g0) {
                    e00 e00Var = o00Var.h0;
                    cn.r(e00Var);
                    cn.h3(e00Var, 2500L);
                }
            }
        }
    }
}
