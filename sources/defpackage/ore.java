package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ore extends c4 {
    public static final Parcelable.Creator<ore> CREATOR = new lee((byte) 18);
    public final int a;

    public ore(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.s(parcel, r);
    }
}
