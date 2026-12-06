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
public final class upd extends gcd implements IInterface {
    public static final zi6 i = new zi6("MediaRouterProxy", null);
    public final z07 b;
    public final re1 c;
    public final HashMap d;
    public final drd e;
    public final boolean f;

    public upd(Context context, z07 z07Var, re1 re1Var, wd4 wd4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = z07Var;
        this.c = re1Var;
        int i2 = Build.VERSION.SDK_INT;
        zi6 zi6Var = i;
        if (i2 <= 32) {
            Log.i(zi6Var.a, zi6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        zi6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new drd(re1Var);
        Intent intent = new Intent(context, c57.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            lif.a(nef.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        wd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new bec(this, re1Var, false, (byte) 13));
    }

    public final void T(f27 f27Var) {
        uo3 uo3Var;
        this.b.getClass();
        z07.b();
        z35 c = z07.c();
        c.D = f27Var;
        if (f27Var != null) {
            uo3Var = new uo3(c, f27Var, (byte) 6);
        } else {
            uo3Var = null;
        }
        uo3 uo3Var2 = c.C;
        if (uo3Var2 != null) {
            uo3Var2.o();
        }
        c.C = uo3Var;
        if (uo3Var != null) {
            c.l();
        }
    }

    public final void U(r07 r07Var, int i2) {
        Set<s07> set = (Set) this.d.get(r07Var);
        if (set != null) {
            for (s07 s07Var : set) {
                this.b.a(r07Var, s07Var, i2);
            }
        }
    }

    public final void V(r07 r07Var) {
        Set<s07> set = (Set) this.d.get(r07Var);
        if (set != null) {
            for (s07 s07Var : set) {
                this.b.h(s07Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        pld pldVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        z07 z07Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ntd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof pld) {
                        pldVar = (pld) queryLocalInterface;
                    } else {
                        pldVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ntd.b(parcel);
                r07 b = r07.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new vmd(pldVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ntd.b(parcel);
                r07 b2 = r07.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new ag9(Looper.getMainLooper(), (byte) 3).post(new br(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ntd.b(parcel);
                r07 b3 = r07.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new ag9(Looper.getMainLooper(), (byte) 3).post(new dw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ntd.b(parcel);
                r07 b4 = r07.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    z07Var.getClass();
                    z07.b();
                    z35 c = z07.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            b17 b17Var = c.u;
                            if (b17Var != null && b17Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                x07 x07Var = (x07) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && x07Var.d()) || ((z && !x07Var.d() && x07Var.c() != c.r) || !x07Var.h(b4))) {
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
                ntd.b(parcel);
                zi6 zi6Var = i;
                zi6Var.b("select route with routeId = %s", readString);
                z07Var.getClass();
                z07.b();
                ArrayList arrayList2 = z07.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        x07 x07Var2 = (x07) obj;
                        if (x07Var2.c.equals(readString)) {
                            zi6Var.b("media route is found and selected", new Object[0]);
                            z07.b();
                            z07.c().i(x07Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                z07Var.getClass();
                z07.b();
                x07 x07Var3 = z07.c().v;
                if (x07Var3 != null) {
                    z07.b();
                    z07.c().i(x07Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                fpb.c("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                z07Var.getClass();
                z07.b();
                x07 x07Var4 = z07.c().v;
                if (x07Var4 != null) {
                    boolean equals = z07.f().c.equals(x07Var4.c);
                    parcel2.writeNoException();
                    int i6 = ntd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                fpb.c("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ntd.b(parcel);
                z07Var.getClass();
                z07.b();
                ArrayList arrayList3 = z07.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        x07 x07Var5 = (x07) obj2;
                        if (x07Var5.c.equals(readString2)) {
                            bundle = x07Var5.s;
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
                z07Var.getClass();
                String str = z07.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<s07> set : hashMap.values()) {
                    for (s07 s07Var : set) {
                        z07Var.h(s07Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                z07Var.getClass();
                z07.b();
                x07 x07Var6 = z07.c().w;
                if (x07Var6 != null && z07.f().c.equals(x07Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ntd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ntd.b(parcel);
                z07Var.getClass();
                z07.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
