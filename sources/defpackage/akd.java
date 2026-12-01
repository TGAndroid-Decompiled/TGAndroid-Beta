package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class akd extends iz6 {
    public static final ph6 b = new ph6("MediaRouterCallback", null);
    public final vid a;

    public akd(vid vidVar) {
        w1f.h(vidVar);
        this.a = vidVar;
    }

    @Override
    public final void d(nz6 nz6Var) {
        try {
            vid vidVar = this.a;
            String str = nz6Var.c;
            Bundle bundle = nz6Var.s;
            Parcel R = vidVar.R();
            R.writeString(str);
            sqd.c(R, bundle);
            vidVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", vid.class.getSimpleName());
        }
    }

    @Override
    public final void e(nz6 nz6Var) {
        try {
            vid vidVar = this.a;
            String str = nz6Var.c;
            Bundle bundle = nz6Var.s;
            Parcel R = vidVar.R();
            R.writeString(str);
            sqd.c(R, bundle);
            vidVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", vid.class.getSimpleName());
        }
    }

    @Override
    public final void f(nz6 nz6Var) {
        try {
            vid vidVar = this.a;
            String str = nz6Var.c;
            Bundle bundle = nz6Var.s;
            Parcel R = vidVar.R();
            R.writeString(str);
            sqd.c(R, bundle);
            vidVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", vid.class.getSimpleName());
        }
    }

    @Override
    public final void h(pz6 pz6Var, nz6 nz6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        vid vidVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = nz6Var.c;
        ph6 ph6Var = b;
        Log.i(ph6Var.a, ph6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (nz6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(nz6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    pz6.b();
                    ArrayList arrayList = pz6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        nz6 nz6Var2 = (nz6) obj;
                        str = nz6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(nz6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ph6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ph6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", vid.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = vidVar.T(vidVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = nz6Var.s;
        if (readInt >= 220400000) {
            Parcel R = vidVar.R();
            R.writeString(str);
            R.writeString(str2);
            sqd.c(R, bundle);
            vidVar.V(R, 8);
            return;
        }
        Parcel R2 = vidVar.R();
        R2.writeString(str);
        sqd.c(R2, bundle);
        vidVar.V(R2, 4);
    }

    @Override
    public final void j(pz6 pz6Var, nz6 nz6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = nz6Var.c;
        ph6 ph6Var = b;
        Log.i(ph6Var.a, ph6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (nz6Var.l != 1) {
            ph6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            vid vidVar = this.a;
            Bundle bundle = nz6Var.s;
            Parcel R = vidVar.R();
            R.writeString(str);
            sqd.c(R, bundle);
            R.writeInt(i);
            vidVar.V(R, 6);
        } catch (RemoteException e) {
            ph6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", vid.class.getSimpleName());
        }
    }
}
