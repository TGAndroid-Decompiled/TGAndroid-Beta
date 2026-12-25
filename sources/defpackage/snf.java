package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class snf extends c4 {
    public static final Parcelable.Creator<snf> CREATOR = new grf((byte) 3);
    public final int a;

    public snf(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.s(parcel, r);
    }
}
