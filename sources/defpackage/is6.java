package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class is6 extends c4 {
    public static final Parcelable.Creator<is6> CREATOR = new uhe((byte) 22);
    public final String a;

    public is6(String str) {
        raf.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.s(parcel, r);
    }
}
