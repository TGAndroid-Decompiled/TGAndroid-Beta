package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class imd extends ted {
    public static final bl6 d = new bl6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public imd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<iqd> set = this.b;
            bl6 bl6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(bl6Var.a, bl6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (iqd iqdVar : set) {
                    lqd lqdVar = iqdVar.a;
                    lqd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    lqdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        eza ezaVar = lqdVar.e;
                        o27 o27Var = (o27) ezaVar.c;
                        if (o27Var == null) {
                            o27Var = o27.d((Context) ezaVar.b);
                            ezaVar.c = o27Var;
                        }
                        o27Var.h(lqdVar);
                    } else {
                        new ai9(Looper.getMainLooper(), (byte) 3).post(new ppd(lqdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(bl6Var.a, bl6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (iqd iqdVar2 : set) {
                iqdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        hz7 hz7Var = new hz7(this);
        parcel2.writeNoException();
        awd.d(parcel2, hz7Var);
        return true;
    }
}
