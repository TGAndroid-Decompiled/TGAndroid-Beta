package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class hkg extends xcg {
    public static final ii6 d = new ii6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public hkg() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<gog> set = this.b;
            ii6 ii6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(ii6Var.a, ii6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (gog gogVar : set) {
                    jog jogVar = gogVar.a;
                    jog.f.b("Stopping RouteDiscovery.", new Object[0]);
                    jogVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        mqg mqgVar = jogVar.e;
                        zz6 zz6Var = (zz6) mqgVar.b;
                        if (zz6Var == null) {
                            zz6Var = zz6.d((Context) mqgVar.a);
                            mqgVar.b = zz6Var;
                        }
                        zz6Var.h(jogVar);
                    } else {
                        new od9(Looper.getMainLooper(), (byte) 3).post(new nng(jogVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(ii6Var.a, ii6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (gog gogVar2 : set) {
                gogVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        nw7 nw7Var = new nw7(this);
        parcel2.writeNoException();
        ytg.d(parcel2, nw7Var);
        return true;
    }
}
