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
public final class oig extends h5g implements IInterface {
    public static final zl6 i = new zl6("MediaRouterProxy", null);
    public final x37 b;
    public final cf1 c;
    public final HashMap d;
    public final xjg e;
    public final boolean f;

    public oig(Context context, x37 x37Var, cf1 cf1Var, if4 if4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = x37Var;
        this.c = cf1Var;
        int i2 = Build.VERSION.SDK_INT;
        zl6 zl6Var = i;
        if (i2 <= 32) {
            Log.i(zl6Var.a, zl6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        zl6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new xjg(cf1Var);
        Intent intent = new Intent(context, a87.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            dbi.a(f7i.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        if4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new uk9(this, cf1Var, false, (byte) 24));
    }

    public final void T(d57 d57Var) {
        cl2 cl2Var;
        this.b.getClass();
        x37.b();
        n75 c = x37.c();
        c.D = d57Var;
        if (d57Var != null) {
            cl2Var = new cl2(c, d57Var, (byte) 15);
        } else {
            cl2Var = null;
        }
        cl2 cl2Var2 = c.C;
        if (cl2Var2 != null) {
            cl2Var2.i();
        }
        c.C = cl2Var;
        if (cl2Var != null) {
            c.l();
        }
    }

    public final void U(p37 p37Var, int i2) {
        Set<q37> set = (Set) this.d.get(p37Var);
        if (set != null) {
            for (q37 q37Var : set) {
                this.b.a(p37Var, q37Var, i2);
            }
        }
    }

    public final void V(p37 p37Var) {
        Set<q37> set = (Set) this.d.get(p37Var);
        if (set != null) {
            for (q37 q37Var : set) {
                this.b.h(q37Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        neg negVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        x37 x37Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) jmg.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof neg) {
                        negVar = (neg) queryLocalInterface;
                    } else {
                        negVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                jmg.b(parcel);
                p37 b = p37.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new sfg(negVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                jmg.b(parcel);
                p37 b2 = p37.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new yi9(Looper.getMainLooper(), (byte) 3).post(new vr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                jmg.b(parcel);
                p37 b3 = p37.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new yi9(Looper.getMainLooper(), (byte) 3).post(new trg(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                jmg.b(parcel);
                p37 b4 = p37.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    x37Var.getClass();
                    x37.b();
                    n75 c = x37.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            z37 z37Var = c.u;
                            if (z37Var != null && z37Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                v37 v37Var = (v37) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && v37Var.d()) || ((z && !v37Var.d() && v37Var.c() != c.r) || !v37Var.h(b4))) {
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
                jmg.b(parcel);
                zl6 zl6Var = i;
                zl6Var.b("select route with routeId = %s", readString);
                x37Var.getClass();
                x37.b();
                ArrayList arrayList2 = x37.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        v37 v37Var2 = (v37) obj;
                        if (v37Var2.c.equals(readString)) {
                            zl6Var.b("media route is found and selected", new Object[0]);
                            x37.b();
                            x37.c().i(v37Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                x37Var.getClass();
                x37.b();
                v37 v37Var3 = x37.c().v;
                if (v37Var3 != null) {
                    x37.b();
                    x37.c().i(v37Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                rfe.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                x37Var.getClass();
                x37.b();
                v37 v37Var4 = x37.c().v;
                if (v37Var4 != null) {
                    boolean equals = x37.f().c.equals(v37Var4.c);
                    parcel2.writeNoException();
                    int i6 = jmg.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                rfe.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                jmg.b(parcel);
                x37Var.getClass();
                x37.b();
                ArrayList arrayList3 = x37.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        v37 v37Var5 = (v37) obj2;
                        if (v37Var5.c.equals(readString2)) {
                            bundle = v37Var5.s;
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
                x37Var.getClass();
                String str = x37.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<q37> set : hashMap.values()) {
                    for (q37 q37Var : set) {
                        x37Var.h(q37Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                x37Var.getClass();
                x37.b();
                v37 v37Var6 = x37.c().w;
                if (v37Var6 != null && x37.f().c.equals(v37Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = jmg.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                jmg.b(parcel);
                x37Var.getClass();
                x37.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
