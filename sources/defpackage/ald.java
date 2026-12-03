package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class ald extends b07 {
    public static final ki6 b = new ki6("MediaRouterCallback", null);
    public final ujd a;

    public ald(ujd ujdVar) {
        u2f.h(ujdVar);
        this.a = ujdVar;
    }

    @Override
    public final void d(g07 g07Var) {
        try {
            ujd ujdVar = this.a;
            String str = g07Var.c;
            Bundle bundle = g07Var.s;
            Parcel R = ujdVar.R();
            R.writeString(str);
            srd.c(R, bundle);
            ujdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", ujd.class.getSimpleName());
        }
    }

    @Override
    public final void e(g07 g07Var) {
        try {
            ujd ujdVar = this.a;
            String str = g07Var.c;
            Bundle bundle = g07Var.s;
            Parcel R = ujdVar.R();
            R.writeString(str);
            srd.c(R, bundle);
            ujdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", ujd.class.getSimpleName());
        }
    }

    @Override
    public final void f(g07 g07Var) {
        try {
            ujd ujdVar = this.a;
            String str = g07Var.c;
            Bundle bundle = g07Var.s;
            Parcel R = ujdVar.R();
            R.writeString(str);
            srd.c(R, bundle);
            ujdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", ujd.class.getSimpleName());
        }
    }

    @Override
    public final void h(i07 i07Var, g07 g07Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        ujd ujdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = g07Var.c;
        ki6 ki6Var = b;
        Log.i(ki6Var.a, ki6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (g07Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(g07Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    i07.b();
                    ArrayList arrayList = i07.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        g07 g07Var2 = (g07) obj;
                        str = g07Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(g07Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ki6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ki6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", ujd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = ujdVar.T(ujdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = g07Var.s;
        if (readInt >= 220400000) {
            Parcel R = ujdVar.R();
            R.writeString(str);
            R.writeString(str2);
            srd.c(R, bundle);
            ujdVar.V(R, 8);
            return;
        }
        Parcel R2 = ujdVar.R();
        R2.writeString(str);
        srd.c(R2, bundle);
        ujdVar.V(R2, 4);
    }

    @Override
    public final void j(i07 i07Var, g07 g07Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = g07Var.c;
        ki6 ki6Var = b;
        Log.i(ki6Var.a, ki6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (g07Var.l != 1) {
            ki6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            ujd ujdVar = this.a;
            Bundle bundle = g07Var.s;
            Parcel R = ujdVar.R();
            R.writeString(str);
            srd.c(R, bundle);
            R.writeInt(i);
            ujdVar.V(R, 6);
        } catch (RemoteException e) {
            ki6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", ujd.class.getSimpleName());
        }
    }
}
