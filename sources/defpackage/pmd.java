package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class pmd extends c4 {
    public static final Parcelable.Creator<pmd> CREATOR = new fkd((byte) 15);
    public final int a;
    public final IBinder b;
    public final kv2 c;
    public final boolean d;
    public final boolean e;

    public pmd(int i, IBinder iBinder, kv2 kv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = kv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object iidVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof pmd) {
                    pmd pmdVar = (pmd) obj;
                    if (this.c.equals(pmdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            iidVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof tp5) {
                                iidVar = (tp5) queryLocalInterface;
                            } else {
                                iidVar = new iid(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = pmdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof tp5) {
                                obj2 = (tp5) queryLocalInterface2;
                            } else {
                                obj2 = new iid(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (o9f.a(iidVar, obj2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.f(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        ucf.s(parcel, r);
    }
}
