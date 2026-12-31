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
public final class eqg extends xcg implements IInterface {
    public static final ii6 i = new ii6("MediaRouterProxy", null);
    public final zz6 b;
    public final ne1 c;
    public final HashMap d;
    public final nrg e;
    public final boolean f;

    public eqg(Context context, zz6 zz6Var, ne1 ne1Var, fd4 fd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = zz6Var;
        this.c = ne1Var;
        int i2 = Build.VERSION.SDK_INT;
        ii6 ii6Var = i;
        if (i2 <= 32) {
            Log.i(ii6Var.a, ii6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ii6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new nrg(ne1Var);
        Intent intent = new Intent(context, d47.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            qii.a(sei.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        fd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new rpg(this, ne1Var, (byte) 0));
    }

    public final void T(f17 f17Var) {
        oh2 oh2Var;
        this.b.getClass();
        zz6.b();
        t45 c = zz6.c();
        c.D = f17Var;
        if (f17Var != null) {
            oh2Var = new oh2(c, f17Var);
        } else {
            oh2Var = null;
        }
        oh2 oh2Var2 = c.C;
        if (oh2Var2 != null) {
            oh2Var2.i();
        }
        c.C = oh2Var;
        if (oh2Var != null) {
            c.l();
        }
    }

    public final void U(rz6 rz6Var, int i2) {
        Set<sz6> set = (Set) this.d.get(rz6Var);
        if (set != null) {
            for (sz6 sz6Var : set) {
                this.b.a(rz6Var, sz6Var, i2);
            }
        }
    }

    public final void V(rz6 rz6Var) {
        Set<sz6> set = (Set) this.d.get(rz6Var);
        if (set != null) {
            for (sz6 sz6Var : set) {
                this.b.h(sz6Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        cmg cmgVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        zz6 zz6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ytg.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof cmg) {
                        cmgVar = (cmg) queryLocalInterface;
                    } else {
                        cmgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ytg.b(parcel);
                rz6 b = rz6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new hng(cmgVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ytg.b(parcel);
                rz6 b2 = rz6.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new od9(Looper.getMainLooper(), (byte) 3).post(new xr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ytg.b(parcel);
                rz6 b3 = rz6.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new od9(Looper.getMainLooper(), (byte) 3).post(new hzg(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ytg.b(parcel);
                rz6 b4 = rz6.b((Bundle) ytg.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    zz6Var.getClass();
                    zz6.b();
                    t45 c = zz6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            b07 b07Var = c.u;
                            if (b07Var != null && b07Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                xz6 xz6Var = (xz6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && xz6Var.d()) || ((z && !xz6Var.d() && xz6Var.c() != c.r) || !xz6Var.h(b4))) {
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
                ytg.b(parcel);
                ii6 ii6Var = i;
                ii6Var.b("select route with routeId = %s", readString);
                zz6Var.getClass();
                zz6.b();
                ArrayList arrayList2 = zz6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        xz6 xz6Var2 = (xz6) obj;
                        if (xz6Var2.c.equals(readString)) {
                            ii6Var.b("media route is found and selected", new Object[0]);
                            zz6.b();
                            zz6.c().i(xz6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                zz6Var.getClass();
                zz6.b();
                xz6 xz6Var3 = zz6.c().v;
                if (xz6Var3 != null) {
                    zz6.b();
                    zz6.c().i(xz6Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                une.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                zz6Var.getClass();
                zz6.b();
                xz6 xz6Var4 = zz6.c().v;
                if (xz6Var4 != null) {
                    boolean equals = zz6.f().c.equals(xz6Var4.c);
                    parcel2.writeNoException();
                    int i6 = ytg.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                une.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ytg.b(parcel);
                zz6Var.getClass();
                zz6.b();
                ArrayList arrayList3 = zz6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        xz6 xz6Var5 = (xz6) obj2;
                        if (xz6Var5.c.equals(readString2)) {
                            bundle = xz6Var5.s;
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
                zz6Var.getClass();
                String str = zz6.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<sz6> set : hashMap.values()) {
                    for (sz6 sz6Var : set) {
                        zz6Var.h(sz6Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                zz6Var.getClass();
                zz6.b();
                xz6 xz6Var6 = zz6.c().w;
                if (xz6Var6 != null && zz6.f().c.equals(xz6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ytg.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ytg.b(parcel);
                zz6Var.getClass();
                zz6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
