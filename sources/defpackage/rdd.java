package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class rdd extends c4 {
    public static final Parcelable.Creator<rdd> CREATOR = new hbd((byte) 15);
    public final int a;
    public final IBinder b;
    public final zt2 c;
    public final boolean d;
    public final boolean e;

    public rdd(int i, IBinder iBinder, zt2 zt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = zt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object k9dVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof rdd) {
                    rdd rddVar = (rdd) obj;
                    if (this.c.equals(rddVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            k9dVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof wl5) {
                                k9dVar = (wl5) queryLocalInterface;
                            } else {
                                k9dVar = new k9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = rddVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof wl5) {
                                obj2 = (wl5) queryLocalInterface2;
                            } else {
                                obj2 = new k9d(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (o0f.a(k9dVar, obj2)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.f(parcel, 2, this.b);
        u3f.k(parcel, 3, this.c, i);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u3f.s(parcel, r);
    }
}
