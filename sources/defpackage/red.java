package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class red extends d7d {
    public static final hg6 d = new hg6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public red() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<qid> set = this.b;
            hg6 hg6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(hg6Var.a, hg6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (qid qidVar : set) {
                    tid tidVar = qidVar.a;
                    tid.f.b("Stopping RouteDiscovery.", new Object[0]);
                    tidVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        ufb ufbVar = tidVar.e;
                        iy6 iy6Var = (iy6) ufbVar.c;
                        if (iy6Var == null) {
                            iy6Var = iy6.d((Context) ufbVar.b);
                            ufbVar.c = iy6Var;
                        }
                        iy6Var.h(tidVar);
                    } else {
                        new tb9(Looper.getMainLooper(), (byte) 3).post(new xhd(tidVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(hg6Var.a, hg6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (qid qidVar2 : set) {
                qidVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        gt7 gt7Var = new gt7(this);
        parcel2.writeNoException();
        jod.d(parcel2, gt7Var);
        return true;
    }
}
