package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k7e extends c4 {
    public static final Parcelable.Creator<k7e> CREATOR = new q7e((byte) 0);
    public final int a;

    public k7e(int i) {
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
