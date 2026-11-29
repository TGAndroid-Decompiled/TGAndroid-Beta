package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class rhd extends by6 {
    public static final hg6 b = new hg6("MediaRouterCallback", null);
    public final mgd a;

    public rhd(mgd mgdVar) {
        hze.h(mgdVar);
        this.a = mgdVar;
    }

    @Override
    public final void d(gy6 gy6Var) {
        try {
            mgd mgdVar = this.a;
            String str = gy6Var.c;
            Bundle bundle = gy6Var.s;
            Parcel R = mgdVar.R();
            R.writeString(str);
            jod.c(R, bundle);
            mgdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", mgd.class.getSimpleName());
        }
    }

    @Override
    public final void e(gy6 gy6Var) {
        try {
            mgd mgdVar = this.a;
            String str = gy6Var.c;
            Bundle bundle = gy6Var.s;
            Parcel R = mgdVar.R();
            R.writeString(str);
            jod.c(R, bundle);
            mgdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", mgd.class.getSimpleName());
        }
    }

    @Override
    public final void f(gy6 gy6Var) {
        try {
            mgd mgdVar = this.a;
            String str = gy6Var.c;
            Bundle bundle = gy6Var.s;
            Parcel R = mgdVar.R();
            R.writeString(str);
            jod.c(R, bundle);
            mgdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", mgd.class.getSimpleName());
        }
    }

    @Override
    public final void h(iy6 iy6Var, gy6 gy6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        mgd mgdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = gy6Var.c;
        hg6 hg6Var = b;
        Log.i(hg6Var.a, hg6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (gy6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(gy6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    iy6.b();
                    ArrayList arrayList = iy6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        gy6 gy6Var2 = (gy6) obj;
                        str = gy6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(gy6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                hg6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                hg6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", mgd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = mgdVar.T(mgdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = gy6Var.s;
        if (readInt >= 220400000) {
            Parcel R = mgdVar.R();
            R.writeString(str);
            R.writeString(str2);
            jod.c(R, bundle);
            mgdVar.V(R, 8);
            return;
        }
        Parcel R2 = mgdVar.R();
        R2.writeString(str);
        jod.c(R2, bundle);
        mgdVar.V(R2, 4);
    }

    @Override
    public final void j(iy6 iy6Var, gy6 gy6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = gy6Var.c;
        hg6 hg6Var = b;
        Log.i(hg6Var.a, hg6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (gy6Var.l != 1) {
            hg6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            mgd mgdVar = this.a;
            Bundle bundle = gy6Var.s;
            Parcel R = mgdVar.R();
            R.writeString(str);
            jod.c(R, bundle);
            R.writeInt(i);
            mgdVar.V(R, 6);
        } catch (RemoteException e) {
            hg6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", mgd.class.getSimpleName());
        }
    }
}
