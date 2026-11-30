package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ale extends c4 {
    public static final Parcelable.Creator<ale> CREATOR = new w7e((byte) 18);
    public final int a;

    public ale(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.s(parcel, r);
    }
}
