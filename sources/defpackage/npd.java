package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class npd extends k27 {
    public static final el6 b = new el6("MediaRouterCallback", null);
    public final hod a;

    public npd(hod hodVar) {
        n7f.h(hodVar);
        this.a = hodVar;
    }

    @Override
    public final void d(p27 p27Var) {
        try {
            hod hodVar = this.a;
            String str = p27Var.c;
            Bundle bundle = p27Var.s;
            Parcel R = hodVar.R();
            R.writeString(str);
            ewd.c(R, bundle);
            hodVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", hod.class.getSimpleName());
        }
    }

    @Override
    public final void e(p27 p27Var) {
        try {
            hod hodVar = this.a;
            String str = p27Var.c;
            Bundle bundle = p27Var.s;
            Parcel R = hodVar.R();
            R.writeString(str);
            ewd.c(R, bundle);
            hodVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", hod.class.getSimpleName());
        }
    }

    @Override
    public final void f(p27 p27Var) {
        try {
            hod hodVar = this.a;
            String str = p27Var.c;
            Bundle bundle = p27Var.s;
            Parcel R = hodVar.R();
            R.writeString(str);
            ewd.c(R, bundle);
            hodVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", hod.class.getSimpleName());
        }
    }

    @Override
    public final void h(r27 r27Var, p27 p27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        hod hodVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = p27Var.c;
        el6 el6Var = b;
        Log.i(el6Var.a, el6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (p27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(p27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    r27.b();
                    ArrayList arrayList = r27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        p27 p27Var2 = (p27) obj;
                        str = p27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(p27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                el6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                el6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", hod.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = hodVar.T(hodVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = p27Var.s;
        if (readInt >= 220400000) {
            Parcel R = hodVar.R();
            R.writeString(str);
            R.writeString(str2);
            ewd.c(R, bundle);
            hodVar.V(R, 8);
            return;
        }
        Parcel R2 = hodVar.R();
        R2.writeString(str);
        ewd.c(R2, bundle);
        hodVar.V(R2, 4);
    }

    @Override
    public final void j(r27 r27Var, p27 p27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = p27Var.c;
        el6 el6Var = b;
        Log.i(el6Var.a, el6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (p27Var.l != 1) {
            el6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            hod hodVar = this.a;
            Bundle bundle = p27Var.s;
            Parcel R = hodVar.R();
            R.writeString(str);
            ewd.c(R, bundle);
            R.writeInt(i);
            hodVar.V(R, 6);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", hod.class.getSimpleName());
        }
    }
}
