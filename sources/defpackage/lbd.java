package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class lbd extends c4 {
    public static final Parcelable.Creator<lbd> CREATOR = new b9d((byte) 15);
    public final int a;
    public final IBinder b;
    public final cu2 c;
    public final boolean d;
    public final boolean e;

    public lbd(int i, IBinder iBinder, cu2 cu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = cu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object e7dVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof lbd) {
                    lbd lbdVar = (lbd) obj;
                    if (this.c.equals(lbdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            e7dVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof qk5) {
                                e7dVar = (qk5) queryLocalInterface;
                            } else {
                                e7dVar = new e7d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = lbdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof qk5) {
                                obj2 = (qk5) queryLocalInterface2;
                            } else {
                                obj2 = new e7d(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (fye.a(e7dVar, obj2)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.f(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.s(parcel, r);
    }
}
