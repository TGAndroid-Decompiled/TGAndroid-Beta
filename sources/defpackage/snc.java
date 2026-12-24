package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class snc extends c4 {
    public static final Parcelable.Creator<snc> CREATOR = new t0f((byte) 29);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
