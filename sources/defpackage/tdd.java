package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tdd extends c4 {
    public static final Parcelable.Creator<tdd> CREATOR = new e37((byte) 21);
    public final String a;

    public tdd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
