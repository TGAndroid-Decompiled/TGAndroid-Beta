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
public final class gqd extends scd implements IInterface {
    public static final dk6 i = new dk6("MediaRouterProxy", null);
    public final r17 b;
    public final ve1 c;
    public final HashMap d;
    public final prd e;
    public final boolean f;

    public gqd(Context context, r17 r17Var, ve1 ve1Var, zd4 zd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = r17Var;
        this.c = ve1Var;
        int i2 = Build.VERSION.SDK_INT;
        dk6 dk6Var = i;
        if (i2 <= 32) {
            Log.i(dk6Var.a, dk6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        dk6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new prd(ve1Var);
        Intent intent = new Intent(context, u57.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            wif.a(yef.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        zd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qec(this, ve1Var, false, (byte) 13));
    }

    public final void T(x27 x27Var) {
        wo3 wo3Var;
        this.b.getClass();
        r17.b();
        e55 c = r17.c();
        c.D = x27Var;
        if (x27Var != null) {
            wo3Var = new wo3(c, x27Var, (byte) 6);
        } else {
            wo3Var = null;
        }
        wo3 wo3Var2 = c.C;
        if (wo3Var2 != null) {
            wo3Var2.o();
        }
        c.C = wo3Var;
        if (wo3Var != null) {
            c.l();
        }
    }

    public final void U(j17 j17Var, int i2) {
        Set<k17> set = (Set) this.d.get(j17Var);
        if (set != null) {
            for (k17 k17Var : set) {
                this.b.a(j17Var, k17Var, i2);
            }
        }
    }

    public final void V(j17 j17Var) {
        Set<k17> set = (Set) this.d.get(j17Var);
        if (set != null) {
            for (k17 k17Var : set) {
                this.b.h(k17Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        bmd bmdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        r17 r17Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ztd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof bmd) {
                        bmdVar = (bmd) queryLocalInterface;
                    } else {
                        bmdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ztd.b(parcel);
                j17 b = j17.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new hnd(bmdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ztd.b(parcel);
                j17 b2 = j17.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new vg9(Looper.getMainLooper(), (byte) 3).post(new ir(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ztd.b(parcel);
                j17 b3 = j17.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new vg9(Looper.getMainLooper(), (byte) 3).post(new gw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ztd.b(parcel);
                j17 b4 = j17.b((Bundle) ztd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    r17Var.getClass();
                    r17.b();
                    e55 c = r17.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            t17 t17Var = c.u;
                            if (t17Var != null && t17Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                p17 p17Var = (p17) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && p17Var.d()) || ((z && !p17Var.d() && p17Var.c() != c.r) || !p17Var.h(b4))) {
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
                ztd.b(parcel);
                dk6 dk6Var = i;
                dk6Var.b("select route with routeId = %s", readString);
                r17Var.getClass();
                r17.b();
                ArrayList arrayList2 = r17.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        p17 p17Var2 = (p17) obj;
                        if (p17Var2.c.equals(readString)) {
                            dk6Var.b("media route is found and selected", new Object[0]);
                            r17.b();
                            r17.c().i(p17Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                r17Var.getClass();
                r17.b();
                p17 p17Var3 = r17.c().v;
                if (p17Var3 != null) {
                    r17.b();
                    r17.c().i(p17Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                xpb.d("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                r17Var.getClass();
                r17.b();
                p17 p17Var4 = r17.c().v;
                if (p17Var4 != null) {
                    boolean equals = r17.f().c.equals(p17Var4.c);
                    parcel2.writeNoException();
                    int i6 = ztd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                xpb.d("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ztd.b(parcel);
                r17Var.getClass();
                r17.b();
                ArrayList arrayList3 = r17.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        p17 p17Var5 = (p17) obj2;
                        if (p17Var5.c.equals(readString2)) {
                            bundle = p17Var5.s;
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
                r17Var.getClass();
                String str = r17.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<k17> set : hashMap.values()) {
                    for (k17 k17Var : set) {
                        r17Var.h(k17Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                r17Var.getClass();
                r17.b();
                p17 p17Var6 = r17.c().w;
                if (p17Var6 != null && r17.f().c.equals(p17Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ztd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ztd.b(parcel);
                r17Var.getClass();
                r17.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
