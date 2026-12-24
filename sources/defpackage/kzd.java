package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class kzd extends xrd {
    public static final sr6 d = new sr6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public kzd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<i3e> set = this.b;
            sr6 sr6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(sr6Var.a, sr6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (i3e i3eVar : set) {
                    l3e l3eVar = i3eVar.a;
                    l3e.f.b("Stopping RouteDiscovery.", new Object[0]);
                    l3eVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        e6b e6bVar = l3eVar.e;
                        v97 v97Var = (v97) e6bVar.c;
                        if (v97Var == null) {
                            v97Var = v97.d((Context) e6bVar.b);
                            e6bVar.c = v97Var;
                        }
                        v97Var.h(l3eVar);
                    } else {
                        new rq9(Looper.getMainLooper(), (byte) 3).post(new p2e(l3eVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(sr6Var.a, sr6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (i3e i3eVar2 : set) {
                i3eVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        a78 a78Var = new a78(this);
        parcel2.writeNoException();
        a9e.d(parcel2, a78Var);
        return true;
    }
}
