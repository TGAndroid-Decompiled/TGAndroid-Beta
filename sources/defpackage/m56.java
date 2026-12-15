package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m56 extends c4 {
    public static final Parcelable.Creator<m56> CREATOR = new bwd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
