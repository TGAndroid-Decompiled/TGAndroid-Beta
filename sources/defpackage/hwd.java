package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class hwd extends c4 {
    public static final Parcelable.Creator<hwd> CREATOR = new vtd((byte) 15);
    public final int a;
    public final IBinder b;
    public final vx2 c;
    public final boolean d;
    public final boolean e;

    public hwd(int i, IBinder iBinder, vx2 vx2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = vx2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object yrdVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof hwd) {
                    hwd hwdVar = (hwd) obj;
                    if (this.c.equals(hwdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            yrdVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof hv5) {
                                yrdVar = (hv5) queryLocalInterface;
                            } else {
                                yrdVar = new yrd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = hwdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof hv5) {
                                obj2 = (hv5) queryLocalInterface2;
                            } else {
                                obj2 = new yrd(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (tjf.a(yrdVar, obj2)) {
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
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.f(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.s(parcel, r);
    }
}
