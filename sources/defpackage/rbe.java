package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rbe extends c4 {
    public static final Parcelable.Creator<rbe> CREATOR = new obe((byte) 11);
    public final int a;

    public rbe(int i) {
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
