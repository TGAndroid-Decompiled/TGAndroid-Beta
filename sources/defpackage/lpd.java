package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class lpd extends i27 {
    public static final cl6 b = new cl6("MediaRouterCallback", null);
    public final fod a;

    public lpd(fod fodVar) {
        l7f.h(fodVar);
        this.a = fodVar;
    }

    @Override
    public final void d(n27 n27Var) {
        try {
            fod fodVar = this.a;
            String str = n27Var.c;
            Bundle bundle = n27Var.s;
            Parcel R = fodVar.R();
            R.writeString(str);
            cwd.c(R, bundle);
            fodVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", fod.class.getSimpleName());
        }
    }

    @Override
    public final void e(n27 n27Var) {
        try {
            fod fodVar = this.a;
            String str = n27Var.c;
            Bundle bundle = n27Var.s;
            Parcel R = fodVar.R();
            R.writeString(str);
            cwd.c(R, bundle);
            fodVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", fod.class.getSimpleName());
        }
    }

    @Override
    public final void f(n27 n27Var) {
        try {
            fod fodVar = this.a;
            String str = n27Var.c;
            Bundle bundle = n27Var.s;
            Parcel R = fodVar.R();
            R.writeString(str);
            cwd.c(R, bundle);
            fodVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", fod.class.getSimpleName());
        }
    }

    @Override
    public final void h(p27 p27Var, n27 n27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        fod fodVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = n27Var.c;
        cl6 cl6Var = b;
        Log.i(cl6Var.a, cl6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (n27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(n27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    p27.b();
                    ArrayList arrayList = p27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        n27 n27Var2 = (n27) obj;
                        str = n27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(n27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                cl6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                cl6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", fod.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = fodVar.T(fodVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = n27Var.s;
        if (readInt >= 220400000) {
            Parcel R = fodVar.R();
            R.writeString(str);
            R.writeString(str2);
            cwd.c(R, bundle);
            fodVar.V(R, 8);
            return;
        }
        Parcel R2 = fodVar.R();
        R2.writeString(str);
        cwd.c(R2, bundle);
        fodVar.V(R2, 4);
    }

    @Override
    public final void j(p27 p27Var, n27 n27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = n27Var.c;
        cl6 cl6Var = b;
        Log.i(cl6Var.a, cl6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (n27Var.l != 1) {
            cl6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            fod fodVar = this.a;
            Bundle bundle = n27Var.s;
            Parcel R = fodVar.R();
            R.writeString(str);
            cwd.c(R, bundle);
            R.writeInt(i);
            fodVar.V(R, 6);
        } catch (RemoteException e) {
            cl6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", fod.class.getSimpleName());
        }
    }
}
