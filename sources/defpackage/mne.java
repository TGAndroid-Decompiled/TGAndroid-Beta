package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mne extends c4 {
    public static final Parcelable.Creator<mne> CREATOR = new z8e((byte) 27);
    public final int a;
    public final int b;

    public mne(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
