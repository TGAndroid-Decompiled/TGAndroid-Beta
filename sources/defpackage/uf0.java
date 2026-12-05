package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uf0 extends c4 {
    public static final Parcelable.Creator<uf0> CREATOR = new oue((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
