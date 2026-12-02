package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class ued extends c4 {
    public static final Parcelable.Creator<ued> CREATOR = new kcd((byte) 15);
    public final int a;
    public final IBinder b;
    public final ru2 c;
    public final boolean d;
    public final boolean e;

    public ued(int i, IBinder iBinder, ru2 ru2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = ru2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object nadVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof ued) {
                    ued uedVar = (ued) obj;
                    if (this.c.equals(uedVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            nadVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof rm5) {
                                nadVar = (rm5) queryLocalInterface;
                            } else {
                                nadVar = new nad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = uedVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof rm5) {
                                obj2 = (rm5) queryLocalInterface2;
                            } else {
                                obj2 = new nad(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (q1f.a(nadVar, obj2)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.f(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.s(parcel, r);
    }
}
