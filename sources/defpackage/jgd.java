package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class jgd extends c4 {
    public static final Parcelable.Creator<jgd> CREATOR = new ydd((byte) 15);
    public final int a;
    public final IBinder b;
    public final su2 c;
    public final boolean d;
    public final boolean e;

    public jgd(int i, IBinder iBinder, su2 su2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = su2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object bcdVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof jgd) {
                    jgd jgdVar = (jgd) obj;
                    if (this.c.equals(jgdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            bcdVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof zm5) {
                                bcdVar = (zm5) queryLocalInterface;
                            } else {
                                bcdVar = new bcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = jgdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof zm5) {
                                obj2 = (zm5) queryLocalInterface2;
                            } else {
                                obj2 = new bcd(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (k3f.a(bcdVar, obj2)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.f(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.s(parcel, r);
    }
}
