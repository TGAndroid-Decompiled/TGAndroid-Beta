package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oqb extends c4 {
    public static final Parcelable.Creator<oqb> CREATOR = new zre((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
