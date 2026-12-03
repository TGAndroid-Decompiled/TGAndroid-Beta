package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class ted extends c4 {
    public static final Parcelable.Creator<ted> CREATOR = new jcd((byte) 15);
    public final int a;
    public final IBinder b;
    public final su2 c;
    public final boolean d;
    public final boolean e;

    public ted(int i, IBinder iBinder, su2 su2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = su2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object madVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof ted) {
                    ted tedVar = (ted) obj;
                    if (this.c.equals(tedVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            madVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof sm5) {
                                madVar = (sm5) queryLocalInterface;
                            } else {
                                madVar = new mad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = tedVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof sm5) {
                                obj2 = (sm5) queryLocalInterface2;
                            } else {
                                obj2 = new mad(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (p1f.a(madVar, obj2)) {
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
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.f(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.s(parcel, r);
    }
}
