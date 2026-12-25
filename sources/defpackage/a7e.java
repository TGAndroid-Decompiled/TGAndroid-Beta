package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a7e extends c4 {
    public static final Parcelable.Creator<a7e> CREATOR = new u0e((byte) 27);
    public final int a;

    public a7e(int i) {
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
