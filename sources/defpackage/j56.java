package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j56 extends c4 {
    public static final Parcelable.Creator<j56> CREATOR = new pvd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
