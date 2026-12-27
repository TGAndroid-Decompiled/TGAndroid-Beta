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
public final class oof extends dbf implements IInterface {
    public static final lr6 i = new lr6("MediaRouterProxy", null);
    public final n97 b;
    public final kg1 c;
    public final HashMap d;
    public final wpf e;
    public final boolean f;

    public oof(Context context, n97 n97Var, kg1 kg1Var, aj4 aj4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = n97Var;
        this.c = kg1Var;
        int i2 = Build.VERSION.SDK_INT;
        lr6 lr6Var = i;
        if (i2 <= 32) {
            Log.i(lr6Var.a, lr6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        lr6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new wpf(kg1Var);
        Intent intent = new Intent(context, qd7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            chh.a(edh.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        aj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new l8b(this, kg1Var, (byte) 18));
    }

    public final void T(ta7 ta7Var) {
        t63 t63Var;
        this.b.getClass();
        n97.b();
        pb5 c = n97.c();
        c.D = ta7Var;
        if (ta7Var != null) {
            t63Var = new t63(c, ta7Var);
        } else {
            t63Var = null;
        }
        t63 t63Var2 = c.C;
        if (t63Var2 != null) {
            t63Var2.i();
        }
        c.C = t63Var;
        if (t63Var != null) {
            c.l();
        }
    }

    public final void U(f97 f97Var, int i2) {
        Set<g97> set = (Set) this.d.get(f97Var);
        if (set != null) {
            for (g97 g97Var : set) {
                this.b.a(f97Var, g97Var, i2);
            }
        }
    }

    public final void V(f97 f97Var) {
        Set<g97> set = (Set) this.d.get(f97Var);
        if (set != null) {
            for (g97 g97Var : set) {
                this.b.h(g97Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        mkf mkfVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        n97 n97Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) hsf.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof mkf) {
                        mkfVar = (mkf) queryLocalInterface;
                    } else {
                        mkfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                hsf.b(parcel);
                f97 b = f97.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new qlf(mkfVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                hsf.b(parcel);
                f97 b2 = f97.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new lq9(Looper.getMainLooper(), (byte) 3).post(new is(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                hsf.b(parcel);
                f97 b3 = f97.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new lq9(Looper.getMainLooper(), (byte) 3).post(new sxf(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                hsf.b(parcel);
                f97 b4 = f97.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    n97Var.getClass();
                    n97.b();
                    pb5 c = n97.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            p97 p97Var = c.u;
                            if (p97Var != null && p97Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                l97 l97Var = (l97) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && l97Var.d()) || ((z && !l97Var.d() && l97Var.c() != c.r) || !l97Var.h(b4))) {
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
                hsf.b(parcel);
                lr6 lr6Var = i;
                lr6Var.b("select route with routeId = %s", readString);
                n97Var.getClass();
                n97.b();
                ArrayList arrayList2 = n97.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        l97 l97Var2 = (l97) obj;
                        if (l97Var2.c.equals(readString)) {
                            lr6Var.b("media route is found and selected", new Object[0]);
                            n97.b();
                            n97.c().i(l97Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                n97Var.getClass();
                n97.b();
                l97 l97Var3 = n97.c().v;
                if (l97Var3 != null) {
                    n97.b();
                    n97.c().i(l97Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                dld.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                n97Var.getClass();
                n97.b();
                l97 l97Var4 = n97.c().v;
                if (l97Var4 != null) {
                    boolean equals = n97.f().c.equals(l97Var4.c);
                    parcel2.writeNoException();
                    int i6 = hsf.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                dld.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                hsf.b(parcel);
                n97Var.getClass();
                n97.b();
                ArrayList arrayList3 = n97.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        l97 l97Var5 = (l97) obj2;
                        if (l97Var5.c.equals(readString2)) {
                            bundle = l97Var5.s;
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
                n97Var.getClass();
                String str = n97.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<g97> set : hashMap.values()) {
                    for (g97 g97Var : set) {
                        n97Var.h(g97Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                n97Var.getClass();
                n97.b();
                l97 l97Var6 = n97.c().w;
                if (l97Var6 != null && n97.f().c.equals(l97Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = hsf.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                hsf.b(parcel);
                n97Var.getClass();
                n97.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
