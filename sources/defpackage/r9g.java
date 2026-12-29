package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class r9g extends c4 {
    public static final Parcelable.Creator<r9g> CREATOR = new f7g((byte) 15);
    public final int a;
    public final IBinder b;
    public final wu2 c;
    public final boolean d;
    public final boolean e;

    public r9g(int i, IBinder iBinder, wu2 wu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = wu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object i5gVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof r9g) {
                    r9g r9gVar = (r9g) obj;
                    if (this.c.equals(r9gVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            i5gVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof lp5) {
                                i5gVar = (lp5) queryLocalInterface;
                            } else {
                                i5gVar = new i5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = r9gVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof lp5) {
                                obj2 = (lp5) queryLocalInterface2;
                            } else {
                                obj2 = new i5g(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (kxh.a(i5gVar, obj2)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.f(parcel, 2, this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.s(parcel, r);
    }
}
