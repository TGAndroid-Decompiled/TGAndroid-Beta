package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class a1e extends z87 {
    public static final pr6 b = new pr6("MediaRouterCallback", null);
    public final wzd a;

    public a1e(wzd wzdVar) {
        rjf.h(wzdVar);
        this.a = wzdVar;
    }

    @Override
    public final void d(e97 e97Var) {
        try {
            wzd wzdVar = this.a;
            String str = e97Var.c;
            Bundle bundle = e97Var.s;
            Parcel R = wzdVar.R();
            R.writeString(str);
            r7e.c(R, bundle);
            wzdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", wzd.class.getSimpleName());
        }
    }

    @Override
    public final void e(e97 e97Var) {
        try {
            wzd wzdVar = this.a;
            String str = e97Var.c;
            Bundle bundle = e97Var.s;
            Parcel R = wzdVar.R();
            R.writeString(str);
            r7e.c(R, bundle);
            wzdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", wzd.class.getSimpleName());
        }
    }

    @Override
    public final void f(e97 e97Var) {
        try {
            wzd wzdVar = this.a;
            String str = e97Var.c;
            Bundle bundle = e97Var.s;
            Parcel R = wzdVar.R();
            R.writeString(str);
            r7e.c(R, bundle);
            wzdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", wzd.class.getSimpleName());
        }
    }

    @Override
    public final void h(g97 g97Var, e97 e97Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        wzd wzdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = e97Var.c;
        pr6 pr6Var = b;
        Log.i(pr6Var.a, pr6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (e97Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(e97Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    g97.b();
                    ArrayList arrayList = g97.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        e97 e97Var2 = (e97) obj;
                        str = e97Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(e97Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                pr6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                pr6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", wzd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = wzdVar.T(wzdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = e97Var.s;
        if (readInt >= 220400000) {
            Parcel R = wzdVar.R();
            R.writeString(str);
            R.writeString(str2);
            r7e.c(R, bundle);
            wzdVar.V(R, 8);
            return;
        }
        Parcel R2 = wzdVar.R();
        R2.writeString(str);
        r7e.c(R2, bundle);
        wzdVar.V(R2, 4);
    }

    @Override
    public final void j(g97 g97Var, e97 e97Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = e97Var.c;
        pr6 pr6Var = b;
        Log.i(pr6Var.a, pr6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (e97Var.l != 1) {
            pr6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            wzd wzdVar = this.a;
            Bundle bundle = e97Var.s;
            Parcel R = wzdVar.R();
            R.writeString(str);
            r7e.c(R, bundle);
            R.writeInt(i);
            wzdVar.V(R, 6);
        } catch (RemoteException e) {
            pr6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", wzd.class.getSimpleName());
        }
    }
}
