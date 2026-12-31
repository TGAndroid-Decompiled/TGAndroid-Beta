package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class hng extends sz6 {
    public static final ii6 b = new ii6("MediaRouterCallback", null);
    public final cmg a;

    public hng(cmg cmgVar) {
        z6i.h(cmgVar);
        this.a = cmgVar;
    }

    @Override
    public final void d(xz6 xz6Var) {
        try {
            cmg cmgVar = this.a;
            String str = xz6Var.c;
            Bundle bundle = xz6Var.s;
            Parcel R = cmgVar.R();
            R.writeString(str);
            ytg.c(R, bundle);
            cmgVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", cmg.class.getSimpleName());
        }
    }

    @Override
    public final void e(xz6 xz6Var) {
        try {
            cmg cmgVar = this.a;
            String str = xz6Var.c;
            Bundle bundle = xz6Var.s;
            Parcel R = cmgVar.R();
            R.writeString(str);
            ytg.c(R, bundle);
            cmgVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", cmg.class.getSimpleName());
        }
    }

    @Override
    public final void f(xz6 xz6Var) {
        try {
            cmg cmgVar = this.a;
            String str = xz6Var.c;
            Bundle bundle = xz6Var.s;
            Parcel R = cmgVar.R();
            R.writeString(str);
            ytg.c(R, bundle);
            cmgVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", cmg.class.getSimpleName());
        }
    }

    @Override
    public final void h(zz6 zz6Var, xz6 xz6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        cmg cmgVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = xz6Var.c;
        ii6 ii6Var = b;
        Log.i(ii6Var.a, ii6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (xz6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(xz6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    zz6.b();
                    ArrayList arrayList = zz6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        xz6 xz6Var2 = (xz6) obj;
                        str = xz6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(xz6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ii6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ii6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", cmg.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = cmgVar.T(cmgVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = xz6Var.s;
        if (readInt >= 220400000) {
            Parcel R = cmgVar.R();
            R.writeString(str);
            R.writeString(str2);
            ytg.c(R, bundle);
            cmgVar.V(R, 8);
            return;
        }
        Parcel R2 = cmgVar.R();
        R2.writeString(str);
        ytg.c(R2, bundle);
        cmgVar.V(R2, 4);
    }

    @Override
    public final void j(zz6 zz6Var, xz6 xz6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = xz6Var.c;
        ii6 ii6Var = b;
        Log.i(ii6Var.a, ii6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (xz6Var.l != 1) {
            ii6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            cmg cmgVar = this.a;
            Bundle bundle = xz6Var.s;
            Parcel R = cmgVar.R();
            R.writeString(str);
            ytg.c(R, bundle);
            R.writeInt(i);
            cmgVar.V(R, 6);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", cmg.class.getSimpleName());
        }
    }
}
