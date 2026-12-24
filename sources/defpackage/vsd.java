package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class vsd extends n37 {
    public static final ql6 b = new ql6("MediaRouterCallback", null);
    public final prd a;

    public vsd(prd prdVar) {
        saf.h(prdVar);
        this.a = prdVar;
    }

    @Override
    public final void d(s37 s37Var) {
        try {
            prd prdVar = this.a;
            String str = s37Var.c;
            Bundle bundle = s37Var.s;
            Parcel R = prdVar.R();
            R.writeString(str);
            ozd.c(R, bundle);
            prdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", prd.class.getSimpleName());
        }
    }

    @Override
    public final void e(s37 s37Var) {
        try {
            prd prdVar = this.a;
            String str = s37Var.c;
            Bundle bundle = s37Var.s;
            Parcel R = prdVar.R();
            R.writeString(str);
            ozd.c(R, bundle);
            prdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", prd.class.getSimpleName());
        }
    }

    @Override
    public final void f(s37 s37Var) {
        try {
            prd prdVar = this.a;
            String str = s37Var.c;
            Bundle bundle = s37Var.s;
            Parcel R = prdVar.R();
            R.writeString(str);
            ozd.c(R, bundle);
            prdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", prd.class.getSimpleName());
        }
    }

    @Override
    public final void h(u37 u37Var, s37 s37Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        prd prdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = s37Var.c;
        ql6 ql6Var = b;
        Log.i(ql6Var.a, ql6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (s37Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(s37Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    u37.b();
                    ArrayList arrayList = u37.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        s37 s37Var2 = (s37) obj;
                        str = s37Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(s37Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ql6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ql6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", prd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = prdVar.T(prdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = s37Var.s;
        if (readInt >= 220400000) {
            Parcel R = prdVar.R();
            R.writeString(str);
            R.writeString(str2);
            ozd.c(R, bundle);
            prdVar.V(R, 8);
            return;
        }
        Parcel R2 = prdVar.R();
        R2.writeString(str);
        ozd.c(R2, bundle);
        prdVar.V(R2, 4);
    }

    @Override
    public final void j(u37 u37Var, s37 s37Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = s37Var.c;
        ql6 ql6Var = b;
        Log.i(ql6Var.a, ql6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (s37Var.l != 1) {
            ql6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            prd prdVar = this.a;
            Bundle bundle = s37Var.s;
            Parcel R = prdVar.R();
            R.writeString(str);
            ozd.c(R, bundle);
            R.writeInt(i);
            prdVar.V(R, 6);
        } catch (RemoteException e) {
            ql6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", prd.class.getSimpleName());
        }
    }
}
