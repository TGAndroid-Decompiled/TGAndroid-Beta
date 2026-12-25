package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sh0 extends c4 {
    public static final Parcelable.Creator<sh0> CREATOR = new grf((byte) 5);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
