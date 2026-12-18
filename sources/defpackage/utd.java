package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class utd extends c4 {
    public static final Parcelable.Creator<utd> CREATOR = new ird((byte) 15);
    public final int a;
    public final IBinder b;
    public final sw2 c;
    public final boolean d;
    public final boolean e;

    public utd(int i, IBinder iBinder, sw2 sw2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = sw2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object kpdVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof utd) {
                    utd utdVar = (utd) obj;
                    if (this.c.equals(utdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            kpdVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof au5) {
                                kpdVar = (au5) queryLocalInterface;
                            } else {
                                kpdVar = new kpd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = utdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof au5) {
                                obj2 = (au5) queryLocalInterface2;
                            } else {
                                obj2 = new kpd(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (ghf.a(kpdVar, obj2)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.f(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.s(parcel, r);
    }
}
