package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class ogd extends c4 {
    public static final Parcelable.Creator<ogd> CREATOR = new eed((byte) 15);
    public final int a;
    public final IBinder b;
    public final wu2 c;
    public final boolean d;
    public final boolean e;

    public ogd(int i, IBinder iBinder, wu2 wu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = wu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object hcdVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof ogd) {
                    ogd ogdVar = (ogd) obj;
                    if (this.c.equals(ogdVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            hcdVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof fn5) {
                                hcdVar = (fn5) queryLocalInterface;
                            } else {
                                hcdVar = new hcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = ogdVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof fn5) {
                                obj2 = (fn5) queryLocalInterface2;
                            } else {
                                obj2 = new hcd(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (o3f.a(hcdVar, obj2)) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.f(parcel, 2, this.b);
        u6f.k(parcel, 3, this.c, i);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.s(parcel, r);
    }
}
