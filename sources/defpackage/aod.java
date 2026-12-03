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
public final class aod extends lad implements IInterface {
    public static final ki6 i = new ki6("MediaRouterProxy", null);
    public final i07 b;
    public final me1 c;
    public final HashMap d;
    public final ipd e;
    public final boolean f;

    public aod(Context context, i07 i07Var, me1 me1Var, jd4 jd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = i07Var;
        this.c = me1Var;
        int i2 = Build.VERSION.SDK_INT;
        ki6 ki6Var = i;
        if (i2 <= 32) {
            Log.i(ki6Var.a, ki6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ki6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new ipd(me1Var);
        Intent intent = new Intent(context, m47.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            qgf.a(scf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        jd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qib(this, me1Var, false, (byte) 15));
    }

    public final void T(p17 p17Var) {
        oo3 oo3Var;
        this.b.getClass();
        i07.b();
        l35 c = i07.c();
        c.D = p17Var;
        if (p17Var != null) {
            oo3Var = new oo3(c, p17Var, (byte) 6);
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

    public final void U(a07 a07Var, int i2) {
        Set<b07> set = (Set) this.d.get(a07Var);
        if (set != null) {
            for (b07 b07Var : set) {
                this.b.a(a07Var, b07Var, i2);
            }
        }
    }

    public final void V(a07 a07Var) {
        Set<b07> set = (Set) this.d.get(a07Var);
        if (set != null) {
            for (b07 b07Var : set) {
                this.b.h(b07Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        ujd ujdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        i07 i07Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) srd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof ujd) {
                        ujdVar = (ujd) queryLocalInterface;
                    } else {
                        ujdVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                srd.b(parcel);
                a07 b = a07.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new ald(ujdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                srd.b(parcel);
                a07 b2 = a07.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new le9(Looper.getMainLooper(), (byte) 3).post(new wq(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                srd.b(parcel);
                a07 b3 = a07.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new le9(Looper.getMainLooper(), (byte) 3).post(new qv4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                srd.b(parcel);
                a07 b4 = a07.b((Bundle) srd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    i07Var.getClass();
                    i07.b();
                    l35 c = i07.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            k07 k07Var = c.u;
                            if (k07Var != null && k07Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                g07 g07Var = (g07) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && g07Var.d()) || ((z && !g07Var.d() && g07Var.c() != c.r) || !g07Var.h(b4))) {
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
                srd.b(parcel);
                ki6 ki6Var = i;
                ki6Var.b("select route with routeId = %s", readString);
                i07Var.getClass();
                i07.b();
                ArrayList arrayList2 = i07.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        g07 g07Var2 = (g07) obj;
                        if (g07Var2.c.equals(readString)) {
                            ki6Var.b("media route is found and selected", new Object[0]);
                            i07.b();
                            i07.c().i(g07Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                i07Var.getClass();
                i07.b();
                g07 g07Var3 = i07.c().v;
                if (g07Var3 != null) {
                    i07.b();
                    i07.c().i(g07Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                knb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                i07Var.getClass();
                i07.b();
                g07 g07Var4 = i07.c().v;
                if (g07Var4 != null) {
                    boolean equals = i07.f().c.equals(g07Var4.c);
                    parcel2.writeNoException();
                    int i6 = srd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                knb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                srd.b(parcel);
                i07Var.getClass();
                i07.b();
                ArrayList arrayList3 = i07.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        g07 g07Var5 = (g07) obj2;
                        if (g07Var5.c.equals(readString2)) {
                            bundle = g07Var5.s;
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
                i07Var.getClass();
                String str = i07.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<b07> set : hashMap.values()) {
                    for (b07 b07Var : set) {
                        i07Var.h(b07Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                i07Var.getClass();
                i07.b();
                g07 g07Var6 = i07.c().w;
                if (g07Var6 != null && i07.f().c.equals(g07Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = srd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                srd.b(parcel);
                i07Var.getClass();
                i07.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
