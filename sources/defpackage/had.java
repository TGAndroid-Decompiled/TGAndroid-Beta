package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class had extends c4 {
    public static final Parcelable.Creator<had> CREATOR = new p07((byte) 21);
    public final String a;

    public had(String str) {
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
