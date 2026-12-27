package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class rif extends dbf {
    public static final lr6 d = new lr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public rif() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<pmf> set = this.b;
            lr6 lr6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(lr6Var.a, lr6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (pmf pmfVar : set) {
                    smf smfVar = pmfVar.a;
                    smf.f.b("Stopping RouteDiscovery.", new Object[0]);
                    smfVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        x5b x5bVar = smfVar.e;
                        n97 n97Var = (n97) x5bVar.c;
                        if (n97Var == null) {
                            n97Var = n97.d((Context) x5bVar.b);
                            x5bVar.c = n97Var;
                        }
                        n97Var.h(smfVar);
                    } else {
                        new lq9(Looper.getMainLooper(), (byte) 3).post(new wlf(smfVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(lr6Var.a, lr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (pmf pmfVar2 : set) {
                pmfVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        v68 v68Var = new v68(this);
        parcel2.writeNoException();
        hsf.d(parcel2, v68Var);
        return true;
    }
}
