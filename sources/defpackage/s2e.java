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
public final class s2e extends jpd implements IInterface {
    public static final jq6 i = new jq6("MediaRouterProxy", null);
    public final j87 b;
    public final qf1 c;
    public final HashMap d;
    public final a4e e;
    public final boolean f;

    public s2e(Context context, j87 j87Var, qf1 qf1Var, di4 di4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = j87Var;
        this.c = qf1Var;
        int i2 = Build.VERSION.SDK_INT;
        jq6 jq6Var = i;
        if (i2 <= 32) {
            Log.i(jq6Var.a, jq6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        jq6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new a4e(qf1Var);
        Intent intent = new Intent(context, lc7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            jvf.a(krf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        di4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new iga(this, qf1Var, (byte) 21));
    }

    public final void T(p97 p97Var) {
        re3 re3Var;
        this.b.getClass();
        j87.b();
        la5 c = j87.c();
        c.D = p97Var;
        if (p97Var != null) {
            re3Var = new re3(c, p97Var);
        } else {
            re3Var = null;
        }
        re3 re3Var2 = c.C;
        if (re3Var2 != null) {
            re3Var2.k();
        }
        c.C = re3Var;
        if (re3Var != null) {
            c.l();
        }
    }

    public final void U(b87 b87Var, int i2) {
        Set<c87> set = (Set) this.d.get(b87Var);
        if (set != null) {
            for (c87 c87Var : set) {
                this.b.a(b87Var, c87Var, i2);
            }
        }
    }

    public final void V(b87 b87Var) {
        Set<c87> set = (Set) this.d.get(b87Var);
        if (set != null) {
            for (c87 c87Var : set) {
                this.b.h(c87Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        ryd rydVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        j87 j87Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) l6e.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof ryd) {
                        rydVar = (ryd) queryLocalInterface;
                    } else {
                        rydVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                l6e.b(parcel);
                b87 b = b87.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new vzd(rydVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                l6e.b(parcel);
                b87 b2 = b87.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new yo9(Looper.getMainLooper(), (byte) 3).post(new kr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                l6e.b(parcel);
                b87 b3 = b87.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new yo9(Looper.getMainLooper(), (byte) 3).post(new vbe(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                l6e.b(parcel);
                b87 b4 = b87.b((Bundle) l6e.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    j87Var.getClass();
                    j87.b();
                    la5 c = j87.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            l87 l87Var = c.u;
                            if (l87Var != null && l87Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                h87 h87Var = (h87) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && h87Var.d()) || ((z && !h87Var.d() && h87Var.c() != c.r) || !h87Var.h(b4))) {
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
                l6e.b(parcel);
                jq6 jq6Var = i;
                jq6Var.b("select route with routeId = %s", readString);
                j87Var.getClass();
                j87.b();
                ArrayList arrayList2 = j87.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        h87 h87Var2 = (h87) obj;
                        if (h87Var2.c.equals(readString)) {
                            jq6Var.b("media route is found and selected", new Object[0]);
                            j87.b();
                            j87.c().i(h87Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                j87Var.getClass();
                j87.b();
                h87 h87Var3 = j87.c().v;
                if (h87Var3 != null) {
                    j87.b();
                    j87.c().i(h87Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                j87Var.getClass();
                j87.b();
                h87 h87Var4 = j87.c().v;
                if (h87Var4 != null) {
                    boolean equals = j87.f().c.equals(h87Var4.c);
                    parcel2.writeNoException();
                    int i6 = l6e.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                l6e.b(parcel);
                j87Var.getClass();
                j87.b();
                ArrayList arrayList3 = j87.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        h87 h87Var5 = (h87) obj2;
                        if (h87Var5.c.equals(readString2)) {
                            bundle = h87Var5.s;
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
                j87Var.getClass();
                String str = j87.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<c87> set : hashMap.values()) {
                    for (c87 c87Var : set) {
                        j87Var.h(c87Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                j87Var.getClass();
                j87.b();
                h87 h87Var6 = j87.c().w;
                if (h87Var6 != null && j87.f().c.equals(h87Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = l6e.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                l6e.b(parcel);
                j87Var.getClass();
                j87.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
