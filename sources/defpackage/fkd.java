package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class fkd extends scd {
    public static final dk6 d = new dk6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public fkd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<god> set = this.b;
            dk6 dk6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(dk6Var.a, dk6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (god godVar : set) {
                    jod jodVar = godVar.a;
                    jod.f.b("Stopping RouteDiscovery.", new Object[0]);
                    jodVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        sxa sxaVar = jodVar.e;
                        r17 r17Var = (r17) sxaVar.c;
                        if (r17Var == null) {
                            r17Var = r17.d((Context) sxaVar.b);
                            sxaVar.c = r17Var;
                        }
                        r17Var.h(jodVar);
                    } else {
                        new vg9(Looper.getMainLooper(), (byte) 3).post(new nnd(jodVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(dk6Var.a, dk6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (god godVar2 : set) {
                godVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        hy7 hy7Var = new hy7(this);
        parcel2.writeNoException();
        ztd.d(parcel2, hy7Var);
        return true;
    }
}
