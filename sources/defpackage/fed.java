package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fed extends c4 {
    public static final Parcelable.Creator<fed> CREATOR = new e37((byte) 25);
    public final String a;

    public fed(String str) {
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
