package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jrb extends c4 {
    public static final Parcelable.Creator<jrb> CREATOR = new yse((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
