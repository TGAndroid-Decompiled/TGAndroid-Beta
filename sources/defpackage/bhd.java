package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class bhd extends n9d {
    public static final oh6 d = new oh6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public bhd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<ald> set = this.b;
            oh6 oh6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(oh6Var.a, oh6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (ald aldVar : set) {
                    dld dldVar = aldVar.a;
                    dld.f.b("Stopping RouteDiscovery.", new Object[0]);
                    dldVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        xhb xhbVar = dldVar.e;
                        oz6 oz6Var = (oz6) xhbVar.c;
                        if (oz6Var == null) {
                            oz6Var = oz6.d((Context) xhbVar.b);
                            xhbVar.c = oz6Var;
                        }
                        oz6Var.h(dldVar);
                    } else {
                        new vd9(Looper.getMainLooper(), (byte) 3).post(new hkd(dldVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(oh6Var.a, oh6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (ald aldVar2 : set) {
                aldVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        jv7 jv7Var = new jv7(this);
        parcel2.writeNoException();
        tqd.d(parcel2, jv7Var);
        return true;
    }
}
