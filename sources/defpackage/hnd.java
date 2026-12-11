package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class hnd extends k17 {
    public static final dk6 b = new dk6("MediaRouterCallback", null);
    public final bmd a;

    public hnd(bmd bmdVar) {
        f5f.h(bmdVar);
        this.a = bmdVar;
    }

    @Override
    public final void d(p17 p17Var) {
        try {
            bmd bmdVar = this.a;
            String str = p17Var.c;
            Bundle bundle = p17Var.s;
            Parcel R = bmdVar.R();
            R.writeString(str);
            ztd.c(R, bundle);
            bmdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", bmd.class.getSimpleName());
        }
    }

    @Override
    public final void e(p17 p17Var) {
        try {
            bmd bmdVar = this.a;
            String str = p17Var.c;
            Bundle bundle = p17Var.s;
            Parcel R = bmdVar.R();
            R.writeString(str);
            ztd.c(R, bundle);
            bmdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", bmd.class.getSimpleName());
        }
    }

    @Override
    public final void f(p17 p17Var) {
        try {
            bmd bmdVar = this.a;
            String str = p17Var.c;
            Bundle bundle = p17Var.s;
            Parcel R = bmdVar.R();
            R.writeString(str);
            ztd.c(R, bundle);
            bmdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", bmd.class.getSimpleName());
        }
    }

    @Override
    public final void h(r17 r17Var, p17 p17Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        bmd bmdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = p17Var.c;
        dk6 dk6Var = b;
        Log.i(dk6Var.a, dk6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (p17Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(p17Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    r17.b();
                    ArrayList arrayList = r17.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        p17 p17Var2 = (p17) obj;
                        str = p17Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(p17Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                dk6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                dk6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", bmd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = bmdVar.T(bmdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = p17Var.s;
        if (readInt >= 220400000) {
            Parcel R = bmdVar.R();
            R.writeString(str);
            R.writeString(str2);
            ztd.c(R, bundle);
            bmdVar.V(R, 8);
            return;
        }
        Parcel R2 = bmdVar.R();
        R2.writeString(str);
        ztd.c(R2, bundle);
        bmdVar.V(R2, 4);
    }

    @Override
    public final void j(r17 r17Var, p17 p17Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = p17Var.c;
        dk6 dk6Var = b;
        Log.i(dk6Var.a, dk6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (p17Var.l != 1) {
            dk6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            bmd bmdVar = this.a;
            Bundle bundle = p17Var.s;
            Parcel R = bmdVar.R();
            R.writeString(str);
            ztd.c(R, bundle);
            R.writeInt(i);
            bmdVar.V(R, 6);
        } catch (RemoteException e) {
            dk6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", bmd.class.getSimpleName());
        }
    }
}
