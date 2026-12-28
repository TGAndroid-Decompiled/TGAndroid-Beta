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
public final class ueg extends n1g implements IInterface {
    public static final el6 i = new el6("MediaRouterProxy", null);
    public final q27 b;
    public final bf1 c;
    public final HashMap d;
    public final dgg e;
    public final boolean f;

    public ueg(Context context, q27 q27Var, bf1 bf1Var, hf4 hf4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = q27Var;
        this.c = bf1Var;
        int i2 = Build.VERSION.SDK_INT;
        el6 el6Var = i;
        if (i2 <= 32) {
            Log.i(el6Var.a, el6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        el6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new dgg(bf1Var);
        Intent intent = new Intent(context, t67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            k7i.a(m3i.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        hf4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new cj9(this, bf1Var, false, (byte) 24));
    }

    public final void T(w37 w37Var) {
        bl2 bl2Var;
        this.b.getClass();
        q27.b();
        m75 c = q27.c();
        c.D = w37Var;
        if (w37Var != null) {
            bl2Var = new bl2(c, w37Var, (byte) 15);
        } else {
            bl2Var = null;
        }
        bl2 bl2Var2 = c.C;
        if (bl2Var2 != null) {
            bl2Var2.i();
        }
        c.C = bl2Var;
        if (bl2Var != null) {
            c.l();
        }
    }

    public final void U(i27 i27Var, int i2) {
        Set<j27> set = (Set) this.d.get(i27Var);
        if (set != null) {
            for (j27 j27Var : set) {
                this.b.a(i27Var, j27Var, i2);
            }
        }
    }

    public final void V(i27 i27Var) {
        Set<j27> set = (Set) this.d.get(i27Var);
        if (set != null) {
            for (j27 j27Var : set) {
                this.b.h(j27Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        tag tagVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        q27 q27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) pig.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof tag) {
                        tagVar = (tag) queryLocalInterface;
                    } else {
                        tagVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                pig.b(parcel);
                i27 b = i27.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new ybg(tagVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                pig.b(parcel);
                i27 b2 = i27.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new gh9(Looper.getMainLooper(), (byte) 3).post(new vr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                pig.b(parcel);
                i27 b3 = i27.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new gh9(Looper.getMainLooper(), (byte) 3).post(new zng(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                pig.b(parcel);
                i27 b4 = i27.b((Bundle) pig.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    q27Var.getClass();
                    q27.b();
                    m75 c = q27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            s27 s27Var = c.u;
                            if (s27Var != null && s27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                o27 o27Var = (o27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && o27Var.d()) || ((z && !o27Var.d() && o27Var.c() != c.r) || !o27Var.h(b4))) {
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
                pig.b(parcel);
                el6 el6Var = i;
                el6Var.b("select route with routeId = %s", readString);
                q27Var.getClass();
                q27.b();
                ArrayList arrayList2 = q27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        o27 o27Var2 = (o27) obj;
                        if (o27Var2.c.equals(readString)) {
                            el6Var.b("media route is found and selected", new Object[0]);
                            q27.b();
                            q27.c().i(o27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                q27Var.getClass();
                q27.b();
                o27 o27Var3 = q27.c().v;
                if (o27Var3 != null) {
                    q27.b();
                    q27.c().i(o27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                vce.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                q27Var.getClass();
                q27.b();
                o27 o27Var4 = q27.c().v;
                if (o27Var4 != null) {
                    boolean equals = q27.f().c.equals(o27Var4.c);
                    parcel2.writeNoException();
                    int i6 = pig.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                vce.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                pig.b(parcel);
                q27Var.getClass();
                q27.b();
                ArrayList arrayList3 = q27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        o27 o27Var5 = (o27) obj2;
                        if (o27Var5.c.equals(readString2)) {
                            bundle = o27Var5.s;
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
                q27Var.getClass();
                String str = q27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<j27> set : hashMap.values()) {
                    for (j27 j27Var : set) {
                        q27Var.h(j27Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                q27Var.getClass();
                q27.b();
                o27 o27Var6 = q27.c().w;
                if (o27Var6 != null && q27.f().c.equals(o27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = pig.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                pig.b(parcel);
                q27Var.getClass();
                q27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
