package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qff extends c4 {
    public static final Parcelable.Creator<qff> CREATOR = new ejf((byte) 3);
    public final int a;

    public qff(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.s(parcel, r);
    }
}
