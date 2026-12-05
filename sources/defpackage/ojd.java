package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class ojd extends acd {
    public static final ui6 d = new ui6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public ojd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<pnd> set = this.b;
            ui6 ui6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(ui6Var.a, ui6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (pnd pndVar : set) {
                    snd sndVar = pndVar.a;
                    snd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    sndVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        wqb wqbVar = sndVar.e;
                        t07 t07Var = (t07) wqbVar.c;
                        if (t07Var == null) {
                            t07Var = t07.d((Context) wqbVar.b);
                            wqbVar.c = t07Var;
                        }
                        t07Var.h(sndVar);
                    } else {
                        new qf9(Looper.getMainLooper(), (byte) 3).post(new wmd(sndVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(ui6Var.a, ui6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (pnd pndVar2 : set) {
                pndVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        ix7 ix7Var = new ix7(this);
        parcel2.writeNoException();
        itd.d(parcel2, ix7Var);
        return true;
    }
}
