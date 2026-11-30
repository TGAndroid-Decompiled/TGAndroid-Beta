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
public final class ekd extends r6d implements IInterface {
    public static final mf6 i = new mf6("MediaRouterProxy", null);
    public final px6 b;
    public final nd1 c;
    public final HashMap d;
    public final mld e;
    public final boolean f;

    public ekd(Context context, px6 px6Var, nd1 nd1Var, mb4 mb4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = px6Var;
        this.c = nd1Var;
        int i2 = Build.VERSION.SDK_INT;
        mf6 mf6Var = i;
        if (i2 <= 32) {
            Log.i(mf6Var.a, mf6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        mf6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new mld(nd1Var);
        Intent intent = new Intent(context, r17.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            wcf.a(y8f.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        mb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qkc(this, nd1Var, false, (byte) 11));
    }

    public final void T(vy6 vy6Var) {
        zm3 zm3Var;
        this.b.getClass();
        px6.b();
        x05 c = px6.c();
        c.D = vy6Var;
        if (vy6Var != null) {
            zm3Var = new zm3(c, vy6Var, (byte) 5);
        } else {
            zm3Var = null;
        }
        zm3 zm3Var2 = c.C;
        if (zm3Var2 != null) {
            zm3Var2.o();
        }
        c.C = zm3Var;
        if (zm3Var != null) {
            c.l();
        }
    }

    public final void U(hx6 hx6Var, int i2) {
        Set<ix6> set = (Set) this.d.get(hx6Var);
        if (set != null) {
            for (ix6 ix6Var : set) {
                this.b.a(hx6Var, ix6Var, i2);
            }
        }
    }

    public final void V(hx6 hx6Var) {
        Set<ix6> set = (Set) this.d.get(hx6Var);
        if (set != null) {
            for (ix6 ix6Var : set) {
                this.b.h(ix6Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        agd agdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        px6 px6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) xnd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof agd) {
                        agdVar = (agd) queryLocalInterface;
                    } else {
                        agdVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                xnd.b(parcel);
                hx6 b = hx6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new fhd(agdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                xnd.b(parcel);
                hx6 b2 = hx6.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new jb9(Looper.getMainLooper(), (byte) 3).post(new jq(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                xnd.b(parcel);
                hx6 b3 = hx6.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new jb9(Looper.getMainLooper(), (byte) 3).post(new ut4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                xnd.b(parcel);
                hx6 b4 = hx6.b((Bundle) xnd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    px6Var.getClass();
                    px6.b();
                    x05 c = px6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            rx6 rx6Var = c.u;
                            if (rx6Var != null && rx6Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                nx6 nx6Var = (nx6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && nx6Var.d()) || ((z && !nx6Var.d() && nx6Var.c() != c.r) || !nx6Var.h(b4))) {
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
                xnd.b(parcel);
                mf6 mf6Var = i;
                mf6Var.b("select route with routeId = %s", readString);
                px6Var.getClass();
                px6.b();
                ArrayList arrayList2 = px6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        nx6 nx6Var2 = (nx6) obj;
                        if (nx6Var2.c.equals(readString)) {
                            mf6Var.b("media route is found and selected", new Object[0]);
                            px6.b();
                            px6.c().i(nx6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                px6Var.getClass();
                px6.b();
                nx6 nx6Var3 = px6.c().v;
                if (nx6Var3 != null) {
                    px6.b();
                    px6.c().i(nx6Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                wtb.i("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                px6Var.getClass();
                px6.b();
                nx6 nx6Var4 = px6.c().v;
                if (nx6Var4 != null) {
                    boolean equals = px6.f().c.equals(nx6Var4.c);
                    parcel2.writeNoException();
                    int i6 = xnd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                wtb.i("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                xnd.b(parcel);
                px6Var.getClass();
                px6.b();
                ArrayList arrayList3 = px6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        nx6 nx6Var5 = (nx6) obj2;
                        if (nx6Var5.c.equals(readString2)) {
                            bundle = nx6Var5.s;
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
                px6Var.getClass();
                String str = px6.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<ix6> set : hashMap.values()) {
                    for (ix6 ix6Var : set) {
                        px6Var.h(ix6Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                px6Var.getClass();
                px6.b();
                nx6 nx6Var6 = px6.c().w;
                if (nx6Var6 != null && px6.f().c.equals(nx6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = xnd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                xnd.b(parcel);
                px6Var.getClass();
                px6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
