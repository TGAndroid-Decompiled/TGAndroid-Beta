package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ufc extends c4 {
    public static final Parcelable.Creator<ufc> CREATOR = new zre((byte) 29);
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
