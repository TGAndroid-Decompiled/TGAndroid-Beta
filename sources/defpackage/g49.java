package defpackage;

import android.view.View;
import java.io.Serializable;
public final class g49 implements lgc, mgc {
    public final l49 a;

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (accVar.a == 16) {
            Object obj = accVar.H;
            if (!(obj instanceof o49) || !((o49) obj).g) {
                this.a.h0(accVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.f0((acc) obj, (View) obj2);
    }
}
