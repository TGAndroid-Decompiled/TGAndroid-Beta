package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class qmd extends m07 {
    public static final ui6 b = new ui6("MediaRouterCallback", null);
    public final kld a;

    public qmd(kld kldVar) {
        n4f.h(kldVar);
        this.a = kldVar;
    }

    @Override
    public final void d(r07 r07Var) {
        try {
            kld kldVar = this.a;
            String str = r07Var.c;
            Bundle bundle = r07Var.s;
            Parcel R = kldVar.R();
            R.writeString(str);
            itd.c(R, bundle);
            kldVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", kld.class.getSimpleName());
        }
    }

    @Override
    public final void e(r07 r07Var) {
        try {
            kld kldVar = this.a;
            String str = r07Var.c;
            Bundle bundle = r07Var.s;
            Parcel R = kldVar.R();
            R.writeString(str);
            itd.c(R, bundle);
            kldVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", kld.class.getSimpleName());
        }
    }

    @Override
    public final void f(r07 r07Var) {
        try {
            kld kldVar = this.a;
            String str = r07Var.c;
            Bundle bundle = r07Var.s;
            Parcel R = kldVar.R();
            R.writeString(str);
            itd.c(R, bundle);
            kldVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", kld.class.getSimpleName());
        }
    }

    @Override
    public final void h(t07 t07Var, r07 r07Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        kld kldVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = r07Var.c;
        ui6 ui6Var = b;
        Log.i(ui6Var.a, ui6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (r07Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(r07Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    t07.b();
                    ArrayList arrayList = t07.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        r07 r07Var2 = (r07) obj;
                        str = r07Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(r07Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                ui6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                ui6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", kld.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = kldVar.T(kldVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = r07Var.s;
        if (readInt >= 220400000) {
            Parcel R = kldVar.R();
            R.writeString(str);
            R.writeString(str2);
            itd.c(R, bundle);
            kldVar.V(R, 8);
            return;
        }
        Parcel R2 = kldVar.R();
        R2.writeString(str);
        itd.c(R2, bundle);
        kldVar.V(R2, 4);
    }

    @Override
    public final void j(t07 t07Var, r07 r07Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = r07Var.c;
        ui6 ui6Var = b;
        Log.i(ui6Var.a, ui6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (r07Var.l != 1) {
            ui6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            kld kldVar = this.a;
            Bundle bundle = r07Var.s;
            Parcel R = kldVar.R();
            R.writeString(str);
            itd.c(R, bundle);
            R.writeInt(i);
            kldVar.V(R, 6);
        } catch (RemoteException e) {
            ui6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", kld.class.getSimpleName());
        }
    }
}
