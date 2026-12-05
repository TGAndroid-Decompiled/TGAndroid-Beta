package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gic extends c4 {
    public static final Parcelable.Creator<gic> CREATOR = new oue((byte) 29);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
