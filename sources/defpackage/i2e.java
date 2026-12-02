package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i2e extends c4 {
    public static final Parcelable.Creator<i2e> CREATOR = new a1e((byte) 3);
    public final int a;
    public final akd b;

    public i2e(int i, akd akdVar) {
        this.a = i;
        this.b = akdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
