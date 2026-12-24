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
public final class h5e extends xrd implements IInterface {
    public static final sr6 i = new sr6("MediaRouterProxy", null);
    public final v97 b;
    public final qg1 c;
    public final HashMap d;
    public final p6e e;
    public final boolean f;

    public h5e(Context context, v97 v97Var, qg1 qg1Var, hj4 hj4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = v97Var;
        this.c = qg1Var;
        int i2 = Build.VERSION.SDK_INT;
        sr6 sr6Var = i;
        if (i2 <= 32) {
            Log.i(sr6Var.a, sr6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        sr6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new p6e(qg1Var);
        Intent intent = new Intent(context, yd7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            wxf.a(xtf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        hj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new s8b(this, qg1Var, (byte) 18));
    }

    public final void T(bb7 bb7Var) {
        b73 b73Var;
        this.b.getClass();
        v97.b();
        vb5 c = v97.c();
        c.D = bb7Var;
        if (bb7Var != null) {
            b73Var = new b73(c, bb7Var);
        } else {
            b73Var = null;
        }
        b73 b73Var2 = c.C;
        if (b73Var2 != null) {
            b73Var2.i();
        }
        c.C = b73Var;
        if (b73Var != null) {
            c.l();
        }
    }

    public final void U(n97 n97Var, int i2) {
        Set<o97> set = (Set) this.d.get(n97Var);
        if (set != null) {
            for (o97 o97Var : set) {
                this.b.a(n97Var, o97Var, i2);
            }
        }
    }

    public final void V(n97 n97Var) {
        Set<o97> set = (Set) this.d.get(n97Var);
        if (set != null) {
            for (o97 o97Var : set) {
                this.b.h(o97Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        f1e f1eVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        v97 v97Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) a9e.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof f1e) {
                        f1eVar = (f1e) queryLocalInterface;
                    } else {
                        f1eVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                a9e.b(parcel);
                n97 b = n97.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new j2e(f1eVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                a9e.b(parcel);
                n97 b2 = n97.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new rq9(Looper.getMainLooper(), (byte) 3).post(new ks(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                a9e.b(parcel);
                n97 b3 = n97.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new rq9(Looper.getMainLooper(), (byte) 3).post(new mee(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                a9e.b(parcel);
                n97 b4 = n97.b((Bundle) a9e.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    v97Var.getClass();
                    v97.b();
                    vb5 c = v97.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            x97 x97Var = c.u;
                            if (x97Var != null && x97Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                t97 t97Var = (t97) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && t97Var.d()) || ((z && !t97Var.d() && t97Var.c() != c.r) || !t97Var.h(b4))) {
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
                a9e.b(parcel);
                sr6 sr6Var = i;
                sr6Var.b("select route with routeId = %s", readString);
                v97Var.getClass();
                v97.b();
                ArrayList arrayList2 = v97.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        t97 t97Var2 = (t97) obj;
                        if (t97Var2.c.equals(readString)) {
                            sr6Var.b("media route is found and selected", new Object[0]);
                            v97.b();
                            v97.c().i(t97Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                v97Var.getClass();
                v97.b();
                t97 t97Var3 = v97.c().v;
                if (t97Var3 != null) {
                    v97.b();
                    v97.c().i(t97Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                w5c.h("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                v97Var.getClass();
                v97.b();
                t97 t97Var4 = v97.c().v;
                if (t97Var4 != null) {
                    boolean equals = v97.f().c.equals(t97Var4.c);
                    parcel2.writeNoException();
                    int i6 = a9e.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                w5c.h("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                a9e.b(parcel);
                v97Var.getClass();
                v97.b();
                ArrayList arrayList3 = v97.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        t97 t97Var5 = (t97) obj2;
                        if (t97Var5.c.equals(readString2)) {
                            bundle = t97Var5.s;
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
                v97Var.getClass();
                String str = v97.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<o97> set : hashMap.values()) {
                    for (o97 o97Var : set) {
                        v97Var.h(o97Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                v97Var.getClass();
                v97.b();
                t97 t97Var6 = v97.c().w;
                if (t97Var6 != null && v97.f().c.equals(t97Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = a9e.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                a9e.b(parcel);
                v97Var.getClass();
                v97.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
