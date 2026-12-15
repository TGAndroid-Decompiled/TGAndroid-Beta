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
public final class msd extends xed implements IInterface {
    public static final el6 i = new el6("MediaRouterProxy", null);
    public final r27 b;
    public final ze1 c;
    public final HashMap d;
    public final utd e;
    public final boolean f;

    public msd(Context context, r27 r27Var, ze1 ze1Var, qe4 qe4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = r27Var;
        this.c = ze1Var;
        int i2 = Build.VERSION.SDK_INT;
        el6 el6Var = i;
        if (i2 <= 32) {
            Log.i(el6Var.a, el6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        el6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new utd(ze1Var);
        Intent intent = new Intent(context, v67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            clf.a(ehf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        qe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new ugc(this, ze1Var, false, (byte) 13));
    }

    public final void T(y37 y37Var) {
        lp3 lp3Var;
        this.b.getClass();
        r27.b();
        y55 c = r27.c();
        c.D = y37Var;
        if (y37Var != null) {
            lp3Var = new lp3(c, y37Var, (byte) 6);
        } else {
            lp3Var = null;
        }
        lp3 lp3Var2 = c.C;
        if (lp3Var2 != null) {
            lp3Var2.o();
        }
        c.C = lp3Var;
        if (lp3Var != null) {
            c.l();
        }
    }

    public final void U(j27 j27Var, int i2) {
        Set<k27> set = (Set) this.d.get(j27Var);
        if (set != null) {
            for (k27 k27Var : set) {
                this.b.a(j27Var, k27Var, i2);
            }
        }
    }

    public final void V(j27 j27Var) {
        Set<k27> set = (Set) this.d.get(j27Var);
        if (set != null) {
            for (k27 k27Var : set) {
                this.b.h(k27Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        hod hodVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        r27 r27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ewd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof hod) {
                        hodVar = (hod) queryLocalInterface;
                    } else {
                        hodVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ewd.b(parcel);
                j27 b = j27.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new npd(hodVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ewd.b(parcel);
                j27 b2 = j27.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new di9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ewd.b(parcel);
                j27 b3 = j27.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new di9(Looper.getMainLooper(), (byte) 3).post(new yw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ewd.b(parcel);
                j27 b4 = j27.b((Bundle) ewd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    r27Var.getClass();
                    r27.b();
                    y55 c = r27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            t27 t27Var = c.u;
                            if (t27Var != null && t27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                p27 p27Var = (p27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && p27Var.d()) || ((z && !p27Var.d() && p27Var.c() != c.r) || !p27Var.h(b4))) {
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
                ewd.b(parcel);
                el6 el6Var = i;
                el6Var.b("select route with routeId = %s", readString);
                r27Var.getClass();
                r27.b();
                ArrayList arrayList2 = r27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        p27 p27Var2 = (p27) obj;
                        if (p27Var2.c.equals(readString)) {
                            el6Var.b("media route is found and selected", new Object[0]);
                            r27.b();
                            r27.c().i(p27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                r27Var.getClass();
                r27.b();
                p27 p27Var3 = r27.c().v;
                if (p27Var3 != null) {
                    r27.b();
                    r27.c().i(p27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                vrb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                r27Var.getClass();
                r27.b();
                p27 p27Var4 = r27.c().v;
                if (p27Var4 != null) {
                    boolean equals = r27.f().c.equals(p27Var4.c);
                    parcel2.writeNoException();
                    int i6 = ewd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                vrb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ewd.b(parcel);
                r27Var.getClass();
                r27.b();
                ArrayList arrayList3 = r27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        p27 p27Var5 = (p27) obj2;
                        if (p27Var5.c.equals(readString2)) {
                            bundle = p27Var5.s;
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
                r27Var.getClass();
                String str = r27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<k27> set : hashMap.values()) {
                    for (k27 k27Var : set) {
                        r27Var.h(k27Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                r27Var.getClass();
                r27.b();
                p27 p27Var6 = r27.c().w;
                if (p27Var6 != null && r27.f().c.equals(p27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ewd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ewd.b(parcel);
                r27Var.getClass();
                r27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
