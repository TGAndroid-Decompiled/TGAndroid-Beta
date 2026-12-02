package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
public final class ry extends ResultReceiver {
    public final WeakReference a;
    public final int b;

    public ry(wy wyVar, int i) {
        super(new Handler(Looper.getMainLooper()));
        this.a = new WeakReference(wyVar);
        this.b = i;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        wy wyVar = (wy) this.a.get();
        if (wyVar != null && !wyVar.N) {
            if (this.b == wyVar.c0 && wyVar.b0 >= 0) {
                if (i == 0) {
                    wyVar.t();
                } else if ((i == 3 || i == 1) && !wyVar.d0) {
                    ny nyVar = wyVar.e0;
                    ol.r(nyVar);
                    ol.e3(nyVar, 2500L);
                }
            }
        }
    }
}
