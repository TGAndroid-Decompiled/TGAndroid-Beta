package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class vmd extends s07 {
    public static final zi6 b = new zi6("MediaRouterCallback", null);
    public final pld a;

    public vmd(pld pldVar) {
        r4f.h(pldVar);
        this.a = pldVar;
    }

    @Override
    public final void d(x07 x07Var) {
        try {
            pld pldVar = this.a;
            String str = x07Var.c;
            Bundle bundle = x07Var.s;
            Parcel R = pldVar.R();
            R.writeString(str);
            ntd.c(R, bundle);
            pldVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", pld.class.getSimpleName());
        }
    }

    @Override
    public final void e(x07 x07Var) {
        try {
            pld pldVar = this.a;
            String str = x07Var.c;
            Bundle bundle = x07Var.s;
            Parcel R = pldVar.R();
            R.writeString(str);
            ntd.c(R, bundle);
            pldVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", pld.class.getSimpleName());
        }
    }

    @Override
    public final void f(x07 x07Var) {
        try {
            pld pldVar = this.a;
            String str = x07Var.c;
            Bundle bundle = x07Var.s;
            Parcel R = pldVar.R();
            R.writeString(str);
            ntd.c(R, bundle);
            pldVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", pld.class.getSimpleName());
        }
    }

    @Override
    public final void h(z07 z07Var, x07 x07Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        pld pldVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = x07Var.c;
        zi6 zi6Var = b;
        Log.i(zi6Var.a, zi6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (x07Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(x07Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    z07.b();
                    ArrayList arrayList = z07.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        x07 x07Var2 = (x07) obj;
                        str = x07Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(x07Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                zi6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                zi6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", pld.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = pldVar.T(pldVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = x07Var.s;
        if (readInt >= 220400000) {
            Parcel R = pldVar.R();
            R.writeString(str);
            R.writeString(str2);
            ntd.c(R, bundle);
            pldVar.V(R, 8);
            return;
        }
        Parcel R2 = pldVar.R();
        R2.writeString(str);
        ntd.c(R2, bundle);
        pldVar.V(R2, 4);
    }

    @Override
    public final void j(z07 z07Var, x07 x07Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = x07Var.c;
        zi6 zi6Var = b;
        Log.i(zi6Var.a, zi6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (x07Var.l != 1) {
            zi6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            pld pldVar = this.a;
            Bundle bundle = x07Var.s;
            Parcel R = pldVar.R();
            R.writeString(str);
            ntd.c(R, bundle);
            R.writeInt(i);
            pldVar.V(R, 6);
        } catch (RemoteException e) {
            zi6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", pld.class.getSimpleName());
        }
    }
}
