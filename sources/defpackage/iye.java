package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iye extends c4 {
    public static final Parcelable.Creator<iye> CREATOR = new yse((byte) 19);
    public final boolean a;

    public iye(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.s(parcel, r);
    }
}
