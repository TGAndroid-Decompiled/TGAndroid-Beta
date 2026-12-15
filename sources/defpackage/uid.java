package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class uid extends c4 {
    public static final Parcelable.Creator<uid> CREATOR = new igd((byte) 15);
    public final int a;
    public final IBinder b;
    public final mv2 c;
    public final boolean d;
    public final boolean e;

    public uid(int i, IBinder iBinder, mv2 mv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = mv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object ledVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof uid) {
                    uid uidVar = (uid) obj;
                    if (this.c.equals(uidVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            ledVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof dp5) {
                                ledVar = (dp5) queryLocalInterface;
                            } else {
                                ledVar = new led(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = uidVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof dp5) {
                                obj2 = (dp5) queryLocalInterface2;
                            } else {
                                obj2 = new led(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (x5f.a(ledVar, obj2)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.f(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.s(parcel, r);
    }
}
