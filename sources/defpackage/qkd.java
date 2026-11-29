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
public final class qkd extends d7d implements IInterface {
    public static final hg6 i = new hg6("MediaRouterProxy", null);
    public final iy6 b;
    public final me1 c;
    public final HashMap d;
    public final yld e;
    public final boolean f;

    public qkd(Context context, iy6 iy6Var, me1 me1Var, tb4 tb4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = iy6Var;
        this.c = me1Var;
        int i2 = Build.VERSION.SDK_INT;
        hg6 hg6Var = i;
        if (i2 <= 32) {
            Log.i(hg6Var.a, hg6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        hg6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new yld(me1Var);
        Intent intent = new Intent(context, l27.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            idf.a(k9f.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        tb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new nmb(this, me1Var, false, (byte) 13));
    }

    public final void T(oz6 oz6Var) {
        wn3 wn3Var;
        this.b.getClass();
        iy6.b();
        t15 c = iy6.c();
        c.D = oz6Var;
        if (oz6Var != null) {
            wn3Var = new wn3(c, oz6Var, (byte) 6);
        } else {
            wn3Var = null;
        }
        wn3 wn3Var2 = c.C;
        if (wn3Var2 != null) {
            wn3Var2.o();
        }
        c.C = wn3Var;
        if (wn3Var != null) {
            c.l();
        }
    }

    public final void U(ay6 ay6Var, int i2) {
        Set<by6> set = (Set) this.d.get(ay6Var);
        if (set != null) {
            for (by6 by6Var : set) {
                this.b.a(ay6Var, by6Var, i2);
            }
        }
    }

    public final void V(ay6 ay6Var) {
        Set<by6> set = (Set) this.d.get(ay6Var);
        if (set != null) {
            for (by6 by6Var : set) {
                this.b.h(by6Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        mgd mgdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        iy6 iy6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) jod.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof mgd) {
                        mgdVar = (mgd) queryLocalInterface;
                    } else {
                        mgdVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                jod.b(parcel);
                ay6 b = ay6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new rhd(mgdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                jod.b(parcel);
                ay6 b2 = ay6.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new tb9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                jod.b(parcel);
                ay6 b3 = ay6.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new tb9(Looper.getMainLooper(), (byte) 3).post(new zt4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                jod.b(parcel);
                ay6 b4 = ay6.b((Bundle) jod.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    iy6Var.getClass();
                    iy6.b();
                    t15 c = iy6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            ky6 ky6Var = c.u;
                            if (ky6Var != null && ky6Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                gy6 gy6Var = (gy6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && gy6Var.d()) || ((z && !gy6Var.d() && gy6Var.c() != c.r) || !gy6Var.h(b4))) {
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
                jod.b(parcel);
                hg6 hg6Var = i;
                hg6Var.b("select route with routeId = %s", readString);
                iy6Var.getClass();
                iy6.b();
                ArrayList arrayList2 = iy6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        gy6 gy6Var2 = (gy6) obj;
                        if (gy6Var2.c.equals(readString)) {
                            hg6Var.b("media route is found and selected", new Object[0]);
                            iy6.b();
                            iy6.c().i(gy6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                iy6Var.getClass();
                iy6.b();
                gy6 gy6Var3 = iy6.c().v;
                if (gy6Var3 != null) {
                    iy6.b();
                    iy6.c().i(gy6Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                okb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                iy6Var.getClass();
                iy6.b();
                gy6 gy6Var4 = iy6.c().v;
                if (gy6Var4 != null) {
                    boolean equals = iy6.f().c.equals(gy6Var4.c);
                    parcel2.writeNoException();
                    int i6 = jod.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                okb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                jod.b(parcel);
                iy6Var.getClass();
                iy6.b();
                ArrayList arrayList3 = iy6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        gy6 gy6Var5 = (gy6) obj2;
                        if (gy6Var5.c.equals(readString2)) {
                            bundle = gy6Var5.s;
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
                iy6Var.getClass();
                String str = iy6.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<by6> set : hashMap.values()) {
                    for (by6 by6Var : set) {
                        iy6Var.h(by6Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                iy6Var.getClass();
                iy6.b();
                gy6 gy6Var6 = iy6.c().w;
                if (gy6Var6 != null && iy6.f().c.equals(gy6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = jod.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                jod.b(parcel);
                iy6Var.getClass();
                iy6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
