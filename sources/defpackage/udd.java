package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class udd extends c4 {
    public static final Parcelable.Creator<udd> CREATOR = new kbd((byte) 15);
    public final int a;
    public final IBinder b;
    public final zt2 c;
    public final boolean d;
    public final boolean e;

    public udd(int i, IBinder iBinder, zt2 zt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = zt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object n9dVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof udd) {
                    udd uddVar = (udd) obj;
                    if (this.c.equals(uddVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            n9dVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof xl5) {
                                n9dVar = (xl5) queryLocalInterface;
                            } else {
                                n9dVar = new n9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = uddVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof xl5) {
                                obj2 = (xl5) queryLocalInterface2;
                            } else {
                                obj2 = new n9d(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (r0f.a(n9dVar, obj2)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.f(parcel, 2, this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        x3f.s(parcel, r);
    }
}
