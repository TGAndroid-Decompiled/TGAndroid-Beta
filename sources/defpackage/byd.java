package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class byd extends oqd {
    public static final pr6 d = new pr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public byd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<z1e> set = this.b;
            pr6 pr6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(pr6Var.a, pr6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (z1e z1eVar : set) {
                    c2e c2eVar = z1eVar.a;
                    c2e.f.b("Stopping RouteDiscovery.", new Object[0]);
                    c2eVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        f5b f5bVar = c2eVar.e;
                        g97 g97Var = (g97) f5bVar.c;
                        if (g97Var == null) {
                            g97Var = g97.d((Context) f5bVar.b);
                            f5bVar.c = g97Var;
                        }
                        g97Var.h(c2eVar);
                    } else {
                        new rp9(Looper.getMainLooper(), (byte) 3).post(new g1e(c2eVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(pr6Var.a, pr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (z1e z1eVar2 : set) {
                z1eVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        m68 m68Var = new m68(this);
        parcel2.writeNoException();
        r7e.d(parcel2, m68Var);
        return true;
    }
}
