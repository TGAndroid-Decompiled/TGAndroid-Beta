package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class ond extends w17 {
    public static final ek6 b = new ek6("MediaRouterCallback", null);
    public final imd a;

    public ond(imd imdVar) {
        o5f.h(imdVar);
        this.a = imdVar;
    }

    @Override
    public final void d(b27 b27Var) {
        try {
            imd imdVar = this.a;
            String str = b27Var.c;
            Bundle bundle = b27Var.s;
            Parcel R = imdVar.R();
            R.writeString(str);
            fud.c(R, bundle);
            imdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", imd.class.getSimpleName());
        }
    }

    @Override
    public final void e(b27 b27Var) {
        try {
            imd imdVar = this.a;
            String str = b27Var.c;
            Bundle bundle = b27Var.s;
            Parcel R = imdVar.R();
            R.writeString(str);
            fud.c(R, bundle);
            imdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", imd.class.getSimpleName());
        }
    }

    @Override
    public final void f(b27 b27Var) {
        try {
            imd imdVar = this.a;
            String str = b27Var.c;
            Bundle bundle = b27Var.s;
            Parcel R = imdVar.R();
            R.writeString(str);
            fud.c(R, bundle);
            imdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", imd.class.getSimpleName());
        }
    }

    @Override
    public final void h(d27 d27Var, b27 b27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        imd imdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = b27Var.c;
        ek6 ek6Var = b;
        Log.i(ek6Var.a, ek6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (b27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(b27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    d27.b();
                    ArrayList arrayList = d27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        b27 b27Var2 = (b27) obj;
                        str = b27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(b27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ek6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ek6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", imd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = imdVar.T(imdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = b27Var.s;
        if (readInt >= 220400000) {
            Parcel R = imdVar.R();
            R.writeString(str);
            R.writeString(str2);
            fud.c(R, bundle);
            imdVar.V(R, 8);
            return;
        }
        Parcel R2 = imdVar.R();
        R2.writeString(str);
        fud.c(R2, bundle);
        imdVar.V(R2, 4);
    }

    @Override
    public final void j(d27 d27Var, b27 b27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = b27Var.c;
        ek6 ek6Var = b;
        Log.i(ek6Var.a, ek6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (b27Var.l != 1) {
            ek6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            imd imdVar = this.a;
            Bundle bundle = b27Var.s;
            Parcel R = imdVar.R();
            R.writeString(str);
            fud.c(R, bundle);
            R.writeInt(i);
            imdVar.V(R, 6);
        } catch (RemoteException e) {
            ek6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", imd.class.getSimpleName());
        }
    }
}
