package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class njd extends c4 {
    public static final Parcelable.Creator<njd> CREATOR = new w47((byte) 25);
    public final String a;

    public njd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
