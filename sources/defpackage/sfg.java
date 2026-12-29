package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class sfg extends q37 {
    public static final zl6 b = new zl6("MediaRouterCallback", null);
    public final neg a;

    public sfg(neg negVar) {
        ryh.h(negVar);
        this.a = negVar;
    }

    @Override
    public final void d(v37 v37Var) {
        try {
            neg negVar = this.a;
            String str = v37Var.c;
            Bundle bundle = v37Var.s;
            Parcel R = negVar.R();
            R.writeString(str);
            jmg.c(R, bundle);
            negVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", neg.class.getSimpleName());
        }
    }

    @Override
    public final void e(v37 v37Var) {
        try {
            neg negVar = this.a;
            String str = v37Var.c;
            Bundle bundle = v37Var.s;
            Parcel R = negVar.R();
            R.writeString(str);
            jmg.c(R, bundle);
            negVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", neg.class.getSimpleName());
        }
    }

    @Override
    public final void f(v37 v37Var) {
        try {
            neg negVar = this.a;
            String str = v37Var.c;
            Bundle bundle = v37Var.s;
            Parcel R = negVar.R();
            R.writeString(str);
            jmg.c(R, bundle);
            negVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", neg.class.getSimpleName());
        }
    }

    @Override
    public final void h(x37 x37Var, v37 v37Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        neg negVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = v37Var.c;
        zl6 zl6Var = b;
        Log.i(zl6Var.a, zl6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (v37Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(v37Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    x37.b();
                    ArrayList arrayList = x37.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        v37 v37Var2 = (v37) obj;
                        str = v37Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(v37Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                zl6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                zl6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", neg.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = negVar.T(negVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = v37Var.s;
        if (readInt >= 220400000) {
            Parcel R = negVar.R();
            R.writeString(str);
            R.writeString(str2);
            jmg.c(R, bundle);
            negVar.V(R, 8);
            return;
        }
        Parcel R2 = negVar.R();
        R2.writeString(str);
        jmg.c(R2, bundle);
        negVar.V(R2, 4);
    }

    @Override
    public final void j(x37 x37Var, v37 v37Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = v37Var.c;
        zl6 zl6Var = b;
        Log.i(zl6Var.a, zl6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (v37Var.l != 1) {
            zl6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            neg negVar = this.a;
            Bundle bundle = v37Var.s;
            Parcel R = negVar.R();
            R.writeString(str);
            jmg.c(R, bundle);
            R.writeInt(i);
            negVar.V(R, 6);
        } catch (RemoteException e) {
            zl6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", neg.class.getSimpleName());
        }
    }
}
