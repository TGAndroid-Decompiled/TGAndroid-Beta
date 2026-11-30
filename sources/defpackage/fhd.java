package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class fhd extends ix6 {
    public static final mf6 b = new mf6("MediaRouterCallback", null);
    public final agd a;

    public fhd(agd agdVar) {
        vye.h(agdVar);
        this.a = agdVar;
    }

    @Override
    public final void d(nx6 nx6Var) {
        try {
            agd agdVar = this.a;
            String str = nx6Var.c;
            Bundle bundle = nx6Var.s;
            Parcel R = agdVar.R();
            R.writeString(str);
            xnd.c(R, bundle);
            agdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", agd.class.getSimpleName());
        }
    }

    @Override
    public final void e(nx6 nx6Var) {
        try {
            agd agdVar = this.a;
            String str = nx6Var.c;
            Bundle bundle = nx6Var.s;
            Parcel R = agdVar.R();
            R.writeString(str);
            xnd.c(R, bundle);
            agdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", agd.class.getSimpleName());
        }
    }

    @Override
    public final void f(nx6 nx6Var) {
        try {
            agd agdVar = this.a;
            String str = nx6Var.c;
            Bundle bundle = nx6Var.s;
            Parcel R = agdVar.R();
            R.writeString(str);
            xnd.c(R, bundle);
            agdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", agd.class.getSimpleName());
        }
    }

    @Override
    public final void h(px6 px6Var, nx6 nx6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        agd agdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = nx6Var.c;
        mf6 mf6Var = b;
        Log.i(mf6Var.a, mf6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (nx6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(nx6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    px6.b();
                    ArrayList arrayList = px6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        nx6 nx6Var2 = (nx6) obj;
                        str = nx6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(nx6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                mf6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                mf6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", agd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = agdVar.T(agdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = nx6Var.s;
        if (readInt >= 220400000) {
            Parcel R = agdVar.R();
            R.writeString(str);
            R.writeString(str2);
            xnd.c(R, bundle);
            agdVar.V(R, 8);
            return;
        }
        Parcel R2 = agdVar.R();
        R2.writeString(str);
        xnd.c(R2, bundle);
        agdVar.V(R2, 4);
    }

    @Override
    public final void j(px6 px6Var, nx6 nx6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = nx6Var.c;
        mf6 mf6Var = b;
        Log.i(mf6Var.a, mf6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (nx6Var.l != 1) {
            mf6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            agd agdVar = this.a;
            Bundle bundle = nx6Var.s;
            Parcel R = agdVar.R();
            R.writeString(str);
            xnd.c(R, bundle);
            R.writeInt(i);
            agdVar.V(R, 6);
        } catch (RemoteException e) {
            mf6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", agd.class.getSimpleName());
        }
    }
}
