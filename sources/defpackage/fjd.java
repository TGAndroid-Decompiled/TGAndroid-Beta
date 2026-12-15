package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class fjd extends c4 {
    public static final Parcelable.Creator<fjd> CREATOR = new tgd((byte) 15);
    public final int a;
    public final IBinder b;
    public final mv2 c;
    public final boolean d;
    public final boolean e;

    public fjd(int i, IBinder iBinder, mv2 mv2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = mv2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object wedVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof fjd) {
                    fjd fjdVar = (fjd) obj;
                    if (this.c.equals(fjdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            wedVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof gp5) {
                                wedVar = (gp5) queryLocalInterface;
                            } else {
                                wedVar = new wed(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = fjdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof gp5) {
                                obj2 = (gp5) queryLocalInterface2;
                            } else {
                                obj2 = new wed(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (j6f.a(wedVar, obj2)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.f(parcel, 2, this.b);
        o9f.k(parcel, 3, this.c, i);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o9f.s(parcel, r);
    }
}
