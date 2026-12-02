package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jrb extends c4 {
    public static final Parcelable.Creator<jrb> CREATOR = new zse((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
