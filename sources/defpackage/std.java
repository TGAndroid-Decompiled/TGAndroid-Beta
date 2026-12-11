package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class std extends c4 {
    public static final Parcelable.Creator<std> CREATOR = new ytd((byte) 0);
    public final int a;

    public std(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.s(parcel, r);
    }
}
