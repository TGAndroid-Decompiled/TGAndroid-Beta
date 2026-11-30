package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class rcd extends c4 {
    public static final Parcelable.Creator<rcd> CREATOR = new had((byte) 15);
    public final int a;
    public final IBinder b;
    public final gt2 c;
    public final boolean d;
    public final boolean e;

    public rcd(int i, IBinder iBinder, gt2 gt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = gt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object k8dVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof rcd) {
                    rcd rcdVar = (rcd) obj;
                    if (this.c.equals(rcdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            k8dVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof zk5) {
                                k8dVar = (zk5) queryLocalInterface;
                            } else {
                                k8dVar = new k8d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = rcdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof zk5) {
                                obj2 = (zk5) queryLocalInterface2;
                            } else {
                                obj2 = new k8d(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (nze.a(k8dVar, obj2)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.f(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.s(parcel, r);
    }
}
