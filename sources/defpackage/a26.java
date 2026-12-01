package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a26 extends c4 {
    public static final Parcelable.Creator<a26> CREATOR = new oqd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
