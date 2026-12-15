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
public final class isd extends ted implements IInterface {
    public static final bl6 i = new bl6("MediaRouterProxy", null);
    public final o27 b;
    public final ze1 c;
    public final HashMap d;
    public final qtd e;
    public final boolean f;

    public isd(Context context, o27 o27Var, ze1 ze1Var, pe4 pe4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = o27Var;
        this.c = ze1Var;
        int i2 = Build.VERSION.SDK_INT;
        bl6 bl6Var = i;
        if (i2 <= 32) {
            Log.i(bl6Var.a, bl6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        bl6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new qtd(ze1Var);
        Intent intent = new Intent(context, s67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            ykf.a(ahf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        pe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new qgc(this, ze1Var, false, (byte) 13));
    }

    public final void T(v37 v37Var) {
        lp3 lp3Var;
        this.b.getClass();
        o27.b();
        v55 c = o27.c();
        c.D = v37Var;
        if (v37Var != null) {
            lp3Var = new lp3(c, v37Var, (byte) 6);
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

    public final void U(g27 g27Var, int i2) {
        Set<h27> set = (Set) this.d.get(g27Var);
        if (set != null) {
            for (h27 h27Var : set) {
                this.b.a(g27Var, h27Var, i2);
            }
        }
    }

    public final void V(g27 g27Var) {
        Set<h27> set = (Set) this.d.get(g27Var);
        if (set != null) {
            for (h27 h27Var : set) {
                this.b.h(h27Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        dod dodVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        o27 o27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) awd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof dod) {
                        dodVar = (dod) queryLocalInterface;
                    } else {
                        dodVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                awd.b(parcel);
                g27 b = g27.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new jpd(dodVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                awd.b(parcel);
                g27 b2 = g27.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new ai9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                awd.b(parcel);
                g27 b3 = g27.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new ai9(Looper.getMainLooper(), (byte) 3).post(new vw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                awd.b(parcel);
                g27 b4 = g27.b((Bundle) awd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    o27Var.getClass();
                    o27.b();
                    v55 c = o27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            q27 q27Var = c.u;
                            if (q27Var != null && q27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                m27 m27Var = (m27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && m27Var.d()) || ((z && !m27Var.d() && m27Var.c() != c.r) || !m27Var.h(b4))) {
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
                awd.b(parcel);
                bl6 bl6Var = i;
                bl6Var.b("select route with routeId = %s", readString);
                o27Var.getClass();
                o27.b();
                ArrayList arrayList2 = o27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        m27 m27Var2 = (m27) obj;
                        if (m27Var2.c.equals(readString)) {
                            bl6Var.b("media route is found and selected", new Object[0]);
                            o27.b();
                            o27.c().i(m27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                o27Var.getClass();
                o27.b();
                m27 m27Var3 = o27.c().v;
                if (m27Var3 != null) {
                    o27.b();
                    o27.c().i(m27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                prb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                o27Var.getClass();
                o27.b();
                m27 m27Var4 = o27.c().v;
                if (m27Var4 != null) {
                    boolean equals = o27.f().c.equals(m27Var4.c);
                    parcel2.writeNoException();
                    int i6 = awd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                prb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                awd.b(parcel);
                o27Var.getClass();
                o27.b();
                ArrayList arrayList3 = o27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        m27 m27Var5 = (m27) obj2;
                        if (m27Var5.c.equals(readString2)) {
                            bundle = m27Var5.s;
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
                o27Var.getClass();
                String str = o27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<h27> set : hashMap.values()) {
                    for (h27 h27Var : set) {
                        o27Var.h(h27Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                o27Var.getClass();
                o27.b();
                m27 m27Var6 = o27.c().w;
                if (m27Var6 != null && o27.f().c.equals(m27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = awd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                awd.b(parcel);
                o27Var.getClass();
                o27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
