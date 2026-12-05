package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
public final class qpd extends acd implements IInterface {
    public static final ui6 i = new ui6("MediaRouterProxy", null);
    public final t07 b;
    public final me1 c;
    public final HashMap d;
    public final yqd e;
    public final boolean f;

    public qpd(Context context, t07 t07Var, me1 me1Var, sd4 sd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = t07Var;
        this.c = me1Var;
        int i2 = Build.VERSION.SDK_INT;
        ui6 ui6Var = i;
        if (i2 <= 32) {
            Log.i(ui6Var.a, ui6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ui6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new yqd(me1Var);
        Intent intent = new Intent(context, w47.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            fif.a(hef.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        sd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new dkb(this, me1Var, false, (byte) 15));
    }

    public final void T(z17 z17Var) {
        oo3 oo3Var;
        this.b.getClass();
        t07.b();
        t35 c = t07.c();
        c.D = z17Var;
        if (z17Var != null) {
            oo3Var = new oo3(c, z17Var, (byte) 6);
        } else {
            oo3Var = null;
        }
        oo3 oo3Var2 = c.C;
        if (oo3Var2 != null) {
            oo3Var2.o();
        }
        c.C = oo3Var;
        if (oo3Var != null) {
            c.l();
        }
    }

    public final void U(l07 l07Var, int i2) {
        Set<m07> set = (Set) this.d.get(l07Var);
        if (set != null) {
            for (m07 m07Var : set) {
                this.b.a(l07Var, m07Var, i2);
            }
        }
    }

    public final void V(l07 l07Var) {
        Set<m07> set = (Set) this.d.get(l07Var);
        if (set != null) {
            for (m07 m07Var : set) {
                this.b.h(m07Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        kld kldVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        t07 t07Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) itd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof kld) {
                        kldVar = (kld) queryLocalInterface;
                    } else {
                        kldVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                itd.b(parcel);
                l07 b = l07.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new qmd(kldVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                itd.b(parcel);
                l07 b2 = l07.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new qf9(Looper.getMainLooper(), (byte) 3).post(new wq(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                itd.b(parcel);
                l07 b3 = l07.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new qf9(Looper.getMainLooper(), (byte) 3).post(new yv4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                itd.b(parcel);
                l07 b4 = l07.b((Bundle) itd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    t07Var.getClass();
                    t07.b();
                    t35 c = t07.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            v07 v07Var = c.u;
                            if (v07Var != null && v07Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                r07 r07Var = (r07) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && r07Var.d()) || ((z && !r07Var.d() && r07Var.c() != c.r) || !r07Var.h(b4))) {
                                }
                            }
                        }
                        i3 = 1;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 5:
                String readString = parcel.readString();
                itd.b(parcel);
                ui6 ui6Var = i;
                ui6Var.b("select route with routeId = %s", readString);
                t07Var.getClass();
                t07.b();
                ArrayList arrayList2 = t07.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        r07 r07Var2 = (r07) obj;
                        if (r07Var2.c.equals(readString)) {
                            ui6Var.b("media route is found and selected", new Object[0]);
                            t07.b();
                            t07.c().i(r07Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                t07Var.getClass();
                t07.b();
                r07 r07Var3 = t07.c().v;
                if (r07Var3 != null) {
                    t07.b();
                    t07.c().i(r07Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                xob.c("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                t07Var.getClass();
                t07.b();
                r07 r07Var4 = t07.c().v;
                if (r07Var4 != null) {
                    boolean equals = t07.f().c.equals(r07Var4.c);
                    parcel2.writeNoException();
                    int i6 = itd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                xob.c("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                itd.b(parcel);
                t07Var.getClass();
                t07.b();
                ArrayList arrayList3 = t07.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        r07 r07Var5 = (r07) obj2;
                        if (r07Var5.c.equals(readString2)) {
                            bundle = r07Var5.s;
                        }
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                t07Var.getClass();
                String str = t07.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<m07> set : hashMap.values()) {
                    for (m07 m07Var : set) {
                        t07Var.h(m07Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                t07Var.getClass();
                t07.b();
                r07 r07Var6 = t07.c().w;
                if (r07Var6 != null && t07.f().c.equals(r07Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = itd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                itd.b(parcel);
                t07Var.getClass();
                t07.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
