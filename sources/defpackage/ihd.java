package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class ihd extends c4 {
    public static final Parcelable.Creator<ihd> CREATOR = new xed((byte) 15);
    public final int a;
    public final IBinder b;
    public final bv2 c;
    public final boolean d;
    public final boolean e;

    public ihd(int i, IBinder iBinder, bv2 bv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = bv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object addVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof ihd) {
                    ihd ihdVar = (ihd) obj;
                    if (this.c.equals(ihdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            addVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof jo5) {
                                addVar = (jo5) queryLocalInterface;
                            } else {
                                addVar = new add(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = ihdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof jo5) {
                                obj2 = (jo5) queryLocalInterface2;
                            } else {
                                obj2 = new add(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (m4f.a(addVar, obj2)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.f(parcel, 2, this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.s(parcel, r);
    }
}
