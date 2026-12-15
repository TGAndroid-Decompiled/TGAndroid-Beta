package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class icf extends c4 {
    public static final Parcelable.Creator<icf> CREATOR = new wff((byte) 3);
    public final int a;

    public icf(int i) {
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
