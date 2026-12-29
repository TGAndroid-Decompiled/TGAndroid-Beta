package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n6g extends c4 {
    public static final Parcelable.Creator<n6g> CREATOR = new y47((byte) 25);
    public final String a;

    public n6g(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
