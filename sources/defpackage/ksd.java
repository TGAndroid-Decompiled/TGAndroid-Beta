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
public final class ksd extends ved implements IInterface {
    public static final cl6 i = new cl6("MediaRouterProxy", null);
    public final p27 b;
    public final ze1 c;
    public final HashMap d;
    public final std e;
    public final boolean f;

    public ksd(Context context, p27 p27Var, ze1 ze1Var, qe4 qe4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = p27Var;
        this.c = ze1Var;
        int i2 = Build.VERSION.SDK_INT;
        cl6 cl6Var = i;
        if (i2 <= 32) {
            Log.i(cl6Var.a, cl6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        cl6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new std(ze1Var);
        Intent intent = new Intent(context, t67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            alf.a(chf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        qe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new sgc(this, ze1Var, false, (byte) 13));
    }

    public final void T(w37 w37Var) {
        lp3 lp3Var;
        this.b.getClass();
        p27.b();
        w55 c = p27.c();
        c.D = w37Var;
        if (w37Var != null) {
            lp3Var = new lp3(c, w37Var, (byte) 6);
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

    public final void U(h27 h27Var, int i2) {
        Set<i27> set = (Set) this.d.get(h27Var);
        if (set != null) {
            for (i27 i27Var : set) {
                this.b.a(h27Var, i27Var, i2);
            }
        }
    }

    public final void V(h27 h27Var) {
        Set<i27> set = (Set) this.d.get(h27Var);
        if (set != null) {
            for (i27 i27Var : set) {
                this.b.h(i27Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        fod fodVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        p27 p27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) cwd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof fod) {
                        fodVar = (fod) queryLocalInterface;
                    } else {
                        fodVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                cwd.b(parcel);
                h27 b = h27.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new lpd(fodVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                cwd.b(parcel);
                h27 b2 = h27.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new bi9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                cwd.b(parcel);
                h27 b3 = h27.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new bi9(Looper.getMainLooper(), (byte) 3).post(new ww4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                cwd.b(parcel);
                h27 b4 = h27.b((Bundle) cwd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    p27Var.getClass();
                    p27.b();
                    w55 c = p27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            r27 r27Var = c.u;
                            if (r27Var != null && r27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                n27 n27Var = (n27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && n27Var.d()) || ((z && !n27Var.d() && n27Var.c() != c.r) || !n27Var.h(b4))) {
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
                cwd.b(parcel);
                cl6 cl6Var = i;
                cl6Var.b("select route with routeId = %s", readString);
                p27Var.getClass();
                p27.b();
                ArrayList arrayList2 = p27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        n27 n27Var2 = (n27) obj;
                        if (n27Var2.c.equals(readString)) {
                            cl6Var.b("media route is found and selected", new Object[0]);
                            p27.b();
                            p27.c().i(n27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                p27Var.getClass();
                p27.b();
                n27 n27Var3 = p27.c().v;
                if (n27Var3 != null) {
                    p27.b();
                    p27.c().i(n27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                trb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                p27Var.getClass();
                p27.b();
                n27 n27Var4 = p27.c().v;
                if (n27Var4 != null) {
                    boolean equals = p27.f().c.equals(n27Var4.c);
                    parcel2.writeNoException();
                    int i6 = cwd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                trb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                cwd.b(parcel);
                p27Var.getClass();
                p27.b();
                ArrayList arrayList3 = p27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        n27 n27Var5 = (n27) obj2;
                        if (n27Var5.c.equals(readString2)) {
                            bundle = n27Var5.s;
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
                p27Var.getClass();
                String str = p27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<i27> set : hashMap.values()) {
                    for (i27 i27Var : set) {
                        p27Var.h(i27Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                p27Var.getClass();
                p27.b();
                n27 n27Var6 = p27.c().w;
                if (n27Var6 != null && p27.f().c.equals(n27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = cwd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                cwd.b(parcel);
                p27Var.getClass();
                p27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
