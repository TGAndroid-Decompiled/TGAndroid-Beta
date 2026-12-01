package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tad extends c4 {
    public static final Parcelable.Creator<tad> CREATOR = new p07((byte) 25);
    public final String a;

    public tad(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
