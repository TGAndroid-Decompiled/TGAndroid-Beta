package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class stc extends c4 {
    public static final Parcelable.Creator<stc> CREATOR = new s7f((byte) 29);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
