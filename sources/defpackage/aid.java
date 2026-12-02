package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class aid extends mad {
    public static final ji6 d = new ji6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public aid() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<amd> set = this.b;
            ji6 ji6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(ji6Var.a, ji6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (amd amdVar : set) {
                    dmd dmdVar = amdVar.a;
                    dmd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    dmdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        jpb jpbVar = dmdVar.e;
                        i07 i07Var = (i07) jpbVar.c;
                        if (i07Var == null) {
                            i07Var = i07.d((Context) jpbVar.b);
                            jpbVar.c = i07Var;
                        }
                        i07Var.h(dmdVar);
                    } else {
                        new le9(Looper.getMainLooper(), (byte) 3).post(new hld(dmdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(ji6Var.a, ji6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (amd amdVar2 : set) {
                amdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        zv7 zv7Var = new zv7(this);
        parcel2.writeNoException();
        trd.d(parcel2, zv7Var);
        return true;
    }
}
