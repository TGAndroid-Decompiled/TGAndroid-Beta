package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eg0 extends c4 {
    public static final Parcelable.Creator<eg0> CREATOR = new mve((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
