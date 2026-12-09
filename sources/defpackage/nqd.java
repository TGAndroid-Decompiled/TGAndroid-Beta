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
public final class nqd extends zcd implements IInterface {
    public static final ek6 i = new ek6("MediaRouterProxy", null);
    public final d27 b;
    public final we1 c;
    public final HashMap d;
    public final vrd e;
    public final boolean f;

    public nqd(Context context, d27 d27Var, we1 we1Var, ae4 ae4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = d27Var;
        this.c = we1Var;
        int i2 = Build.VERSION.SDK_INT;
        ek6 ek6Var = i;
        if (i2 <= 32) {
            Log.i(ek6Var.a, ek6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ek6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new vrd(we1Var);
        Intent intent = new Intent(context, g67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            ejf.a(gff.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        ae4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new vec(this, we1Var, false, (byte) 13));
    }

    public final void T(j37 j37Var) {
        xo3 xo3Var;
        this.b.getClass();
        d27.b();
        e55 c = d27.c();
        c.D = j37Var;
        if (j37Var != null) {
            xo3Var = new xo3(c, j37Var, (byte) 6);
        } else {
            xo3Var = null;
        }
        xo3 xo3Var2 = c.C;
        if (xo3Var2 != null) {
            xo3Var2.o();
        }
        c.C = xo3Var;
        if (xo3Var != null) {
            c.l();
        }
    }

    public final void U(v17 v17Var, int i2) {
        Set<w17> set = (Set) this.d.get(v17Var);
        if (set != null) {
            for (w17 w17Var : set) {
                this.b.a(v17Var, w17Var, i2);
            }
        }
    }

    public final void V(v17 v17Var) {
        Set<w17> set = (Set) this.d.get(v17Var);
        if (set != null) {
            for (w17 w17Var : set) {
                this.b.h(w17Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        imd imdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        d27 d27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) fud.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof imd) {
                        imdVar = (imd) queryLocalInterface;
                    } else {
                        imdVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                fud.b(parcel);
                v17 b = v17.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new ond(imdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                fud.b(parcel);
                v17 b2 = v17.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new eh9(Looper.getMainLooper(), (byte) 3).post(new ir(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                fud.b(parcel);
                v17 b3 = v17.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new eh9(Looper.getMainLooper(), (byte) 3).post(new iw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                fud.b(parcel);
                v17 b4 = v17.b((Bundle) fud.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    d27Var.getClass();
                    d27.b();
                    e55 c = d27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            f27 f27Var = c.u;
                            if (f27Var != null && f27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                b27 b27Var = (b27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && b27Var.d()) || ((z && !b27Var.d() && b27Var.c() != c.r) || !b27Var.h(b4))) {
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
                fud.b(parcel);
                ek6 ek6Var = i;
                ek6Var.b("select route with routeId = %s", readString);
                d27Var.getClass();
                d27.b();
                ArrayList arrayList2 = d27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        b27 b27Var2 = (b27) obj;
                        if (b27Var2.c.equals(readString)) {
                            ek6Var.b("media route is found and selected", new Object[0]);
                            d27.b();
                            d27.c().i(b27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                d27Var.getClass();
                d27.b();
                b27 b27Var3 = d27.c().v;
                if (b27Var3 != null) {
                    d27.b();
                    d27.c().i(b27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                bqb.d("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                d27Var.getClass();
                d27.b();
                b27 b27Var4 = d27.c().v;
                if (b27Var4 != null) {
                    boolean equals = d27.f().c.equals(b27Var4.c);
                    parcel2.writeNoException();
                    int i6 = fud.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                bqb.d("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                fud.b(parcel);
                d27Var.getClass();
                d27.b();
                ArrayList arrayList3 = d27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        b27 b27Var5 = (b27) obj2;
                        if (b27Var5.c.equals(readString2)) {
                            bundle = b27Var5.s;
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
                d27Var.getClass();
                String str = d27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<w17> set : hashMap.values()) {
                    for (w17 w17Var : set) {
                        d27Var.h(w17Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                d27Var.getClass();
                d27.b();
                b27 b27Var6 = d27.c().w;
                if (b27Var6 != null && d27.f().c.equals(b27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = fud.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                fud.b(parcel);
                d27Var.getClass();
                d27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
