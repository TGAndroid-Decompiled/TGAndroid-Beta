package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qoe extends c4 {
    public static final Parcelable.Creator<qoe> CREATOR = new obe((byte) 18);
    public final int a;

    public qoe(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.s(parcel, r);
    }
}
