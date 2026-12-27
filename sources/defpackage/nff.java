package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class nff extends c4 {
    public static final Parcelable.Creator<nff> CREATOR = new bdf((byte) 15);
    public final int a;
    public final IBinder b;
    public final nx2 c;
    public final boolean d;
    public final boolean e;

    public nff(int i, IBinder iBinder, nx2 nx2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = nx2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object ebfVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof nff) {
                    nff nffVar = (nff) obj;
                    if (this.c.equals(nffVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            ebfVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof yu5) {
                                ebfVar = (yu5) queryLocalInterface;
                            } else {
                                ebfVar = new ebf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = nffVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof yu5) {
                                obj2 = (yu5) queryLocalInterface2;
                            } else {
                                obj2 = new ebf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (a3h.a(ebfVar, obj2)) {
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
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.f(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.s(parcel, r);
    }
}
