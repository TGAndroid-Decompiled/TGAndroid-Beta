package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class ghg extends e4 {
    public static final Parcelable.Creator<ghg> CREATOR = new veg((byte) 15);
    public final int a;
    public final IBinder b;
    public final gt2 c;
    public final boolean d;
    public final boolean e;

    public ghg(int i, IBinder iBinder, gt2 gt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = gt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object ycgVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof ghg) {
                    ghg ghgVar = (ghg) obj;
                    if (this.c.equals(ghgVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            ycgVar = null;
                        } else {
                            int i = h5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof fm5) {
                                ycgVar = (fm5) queryLocalInterface;
                            } else {
                                ycgVar = new ycg(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = ghgVar.b;
                        if (iBinder2 != null) {
                            int i2 = h5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof fm5) {
                                obj2 = (fm5) queryLocalInterface2;
                            } else {
                                obj2 = new ycg(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (t5i.a(ycgVar, obj2)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.f(parcel, 2, this.b);
        o8i.k(parcel, 3, this.c, i);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.s(parcel, r);
    }
}
