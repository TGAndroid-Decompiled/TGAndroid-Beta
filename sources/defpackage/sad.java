package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sad extends c4 {
    public static final Parcelable.Creator<sad> CREATOR = new q07((byte) 25);
    public final String a;

    public sad(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
