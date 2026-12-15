package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class mmd extends xed {
    public static final el6 d = new el6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public mmd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<mqd> set = this.b;
            el6 el6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(el6Var.a, el6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (mqd mqdVar : set) {
                    pqd pqdVar = mqdVar.a;
                    pqd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    pqdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        hza hzaVar = pqdVar.e;
                        r27 r27Var = (r27) hzaVar.c;
                        if (r27Var == null) {
                            r27Var = r27.d((Context) hzaVar.b);
                            hzaVar.c = r27Var;
                        }
                        r27Var.h(pqdVar);
                    } else {
                        new di9(Looper.getMainLooper(), (byte) 3).post(new tpd(pqdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(el6Var.a, el6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (mqd mqdVar2 : set) {
                mqdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        kz7 kz7Var = new kz7(this);
        parcel2.writeNoException();
        ewd.d(parcel2, kz7Var);
        return true;
    }
}
