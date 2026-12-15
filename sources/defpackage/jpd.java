package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class jpd extends h27 {
    public static final bl6 b = new bl6("MediaRouterCallback", null);
    public final dod a;

    public jpd(dod dodVar) {
        j7f.h(dodVar);
        this.a = dodVar;
    }

    @Override
    public final void d(m27 m27Var) {
        try {
            dod dodVar = this.a;
            String str = m27Var.c;
            Bundle bundle = m27Var.s;
            Parcel R = dodVar.R();
            R.writeString(str);
            awd.c(R, bundle);
            dodVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", dod.class.getSimpleName());
        }
    }

    @Override
    public final void e(m27 m27Var) {
        try {
            dod dodVar = this.a;
            String str = m27Var.c;
            Bundle bundle = m27Var.s;
            Parcel R = dodVar.R();
            R.writeString(str);
            awd.c(R, bundle);
            dodVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", dod.class.getSimpleName());
        }
    }

    @Override
    public final void f(m27 m27Var) {
        try {
            dod dodVar = this.a;
            String str = m27Var.c;
            Bundle bundle = m27Var.s;
            Parcel R = dodVar.R();
            R.writeString(str);
            awd.c(R, bundle);
            dodVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", dod.class.getSimpleName());
        }
    }

    @Override
    public final void h(o27 o27Var, m27 m27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        dod dodVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = m27Var.c;
        bl6 bl6Var = b;
        Log.i(bl6Var.a, bl6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (m27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(m27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    o27.b();
                    ArrayList arrayList = o27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        m27 m27Var2 = (m27) obj;
                        str = m27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(m27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                bl6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                bl6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", dod.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = dodVar.T(dodVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = m27Var.s;
        if (readInt >= 220400000) {
            Parcel R = dodVar.R();
            R.writeString(str);
            R.writeString(str2);
            awd.c(R, bundle);
            dodVar.V(R, 8);
            return;
        }
        Parcel R2 = dodVar.R();
        R2.writeString(str);
        awd.c(R2, bundle);
        dodVar.V(R2, 4);
    }

    @Override
    public final void j(o27 o27Var, m27 m27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = m27Var.c;
        bl6 bl6Var = b;
        Log.i(bl6Var.a, bl6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (m27Var.l != 1) {
            bl6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            dod dodVar = this.a;
            Bundle bundle = m27Var.s;
            Parcel R = dodVar.R();
            R.writeString(str);
            awd.c(R, bundle);
            R.writeInt(i);
            dodVar.V(R, 6);
        } catch (RemoteException e) {
            bl6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", dod.class.getSimpleName());
        }
    }
}
