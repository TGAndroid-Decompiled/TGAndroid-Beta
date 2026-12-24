package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class j2e extends o97 {
    public static final sr6 b = new sr6("MediaRouterCallback", null);
    public final f1e a;

    public j2e(f1e f1eVar) {
        zkf.h(f1eVar);
        this.a = f1eVar;
    }

    @Override
    public final void d(t97 t97Var) {
        try {
            f1e f1eVar = this.a;
            String str = t97Var.c;
            Bundle bundle = t97Var.s;
            Parcel R = f1eVar.R();
            R.writeString(str);
            a9e.c(R, bundle);
            f1eVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", f1e.class.getSimpleName());
        }
    }

    @Override
    public final void e(t97 t97Var) {
        try {
            f1e f1eVar = this.a;
            String str = t97Var.c;
            Bundle bundle = t97Var.s;
            Parcel R = f1eVar.R();
            R.writeString(str);
            a9e.c(R, bundle);
            f1eVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", f1e.class.getSimpleName());
        }
    }

    @Override
    public final void f(t97 t97Var) {
        try {
            f1e f1eVar = this.a;
            String str = t97Var.c;
            Bundle bundle = t97Var.s;
            Parcel R = f1eVar.R();
            R.writeString(str);
            a9e.c(R, bundle);
            f1eVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", f1e.class.getSimpleName());
        }
    }

    @Override
    public final void h(v97 v97Var, t97 t97Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        f1e f1eVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = t97Var.c;
        sr6 sr6Var = b;
        Log.i(sr6Var.a, sr6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (t97Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(t97Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    v97.b();
                    ArrayList arrayList = v97.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        t97 t97Var2 = (t97) obj;
                        str = t97Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(t97Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                sr6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                sr6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", f1e.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = f1eVar.T(f1eVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = t97Var.s;
        if (readInt >= 220400000) {
            Parcel R = f1eVar.R();
            R.writeString(str);
            R.writeString(str2);
            a9e.c(R, bundle);
            f1eVar.V(R, 8);
            return;
        }
        Parcel R2 = f1eVar.R();
        R2.writeString(str);
        a9e.c(R2, bundle);
        f1eVar.V(R2, 4);
    }

    @Override
    public final void j(v97 v97Var, t97 t97Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = t97Var.c;
        sr6 sr6Var = b;
        Log.i(sr6Var.a, sr6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (t97Var.l != 1) {
            sr6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            f1e f1eVar = this.a;
            Bundle bundle = t97Var.s;
            Parcel R = f1eVar.R();
            R.writeString(str);
            a9e.c(R, bundle);
            R.writeInt(i);
            f1eVar.V(R, 6);
        } catch (RemoteException e) {
            sr6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", f1e.class.getSimpleName());
        }
    }
}
