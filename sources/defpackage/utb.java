package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class utb extends c4 {
    public static final Parcelable.Creator<utb> CREATOR = new eve((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
