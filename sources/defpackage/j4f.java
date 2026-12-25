package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j4f extends c4 {
    public static final Parcelable.Creator<j4f> CREATOR = new xpe((byte) 27);
    public final int a;
    public final int b;

    public j4f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.s(parcel, r);
    }
}
