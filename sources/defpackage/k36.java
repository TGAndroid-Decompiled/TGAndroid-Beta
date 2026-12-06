package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k36 extends c4 {
    public static final Parcelable.Creator<k36> CREATOR = new mtd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
