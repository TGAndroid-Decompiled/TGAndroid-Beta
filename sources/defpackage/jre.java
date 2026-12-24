package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jre extends c4 {
    public static final Parcelable.Creator<jre> CREATOR = new gre((byte) 11);
    public final int a;

    public jre(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.s(parcel, r);
    }
}
