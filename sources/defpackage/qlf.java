package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class qlf extends g97 {
    public static final lr6 b = new lr6("MediaRouterCallback", null);
    public final mkf a;

    public qlf(mkf mkfVar) {
        g4h.h(mkfVar);
        this.a = mkfVar;
    }

    @Override
    public final void d(l97 l97Var) {
        try {
            mkf mkfVar = this.a;
            String str = l97Var.c;
            Bundle bundle = l97Var.s;
            Parcel R = mkfVar.R();
            R.writeString(str);
            hsf.c(R, bundle);
            mkfVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", mkf.class.getSimpleName());
        }
    }

    @Override
    public final void e(l97 l97Var) {
        try {
            mkf mkfVar = this.a;
            String str = l97Var.c;
            Bundle bundle = l97Var.s;
            Parcel R = mkfVar.R();
            R.writeString(str);
            hsf.c(R, bundle);
            mkfVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", mkf.class.getSimpleName());
        }
    }

    @Override
    public final void f(l97 l97Var) {
        try {
            mkf mkfVar = this.a;
            String str = l97Var.c;
            Bundle bundle = l97Var.s;
            Parcel R = mkfVar.R();
            R.writeString(str);
            hsf.c(R, bundle);
            mkfVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", mkf.class.getSimpleName());
        }
    }

    @Override
    public final void h(n97 n97Var, l97 l97Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        mkf mkfVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = l97Var.c;
        lr6 lr6Var = b;
        Log.i(lr6Var.a, lr6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (l97Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(l97Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    n97.b();
                    ArrayList arrayList = n97.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        l97 l97Var2 = (l97) obj;
                        str = l97Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(l97Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                lr6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                lr6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", mkf.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = mkfVar.T(mkfVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = l97Var.s;
        if (readInt >= 220400000) {
            Parcel R = mkfVar.R();
            R.writeString(str);
            R.writeString(str2);
            hsf.c(R, bundle);
            mkfVar.V(R, 8);
            return;
        }
        Parcel R2 = mkfVar.R();
        R2.writeString(str);
        hsf.c(R2, bundle);
        mkfVar.V(R2, 4);
    }

    @Override
    public final void j(n97 n97Var, l97 l97Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = l97Var.c;
        lr6 lr6Var = b;
        Log.i(lr6Var.a, lr6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (l97Var.l != 1) {
            lr6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            mkf mkfVar = this.a;
            Bundle bundle = l97Var.s;
            Parcel R = mkfVar.R();
            R.writeString(str);
            hsf.c(R, bundle);
            R.writeInt(i);
            mkfVar.V(R, 6);
        } catch (RemoteException e) {
            lr6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", mkf.class.getSimpleName());
        }
    }
}
