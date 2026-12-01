package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b9e extends c4 {
    public static final Parcelable.Creator<b9e> CREATOR = new a9e((byte) 8);
    public final String a;

    public b9e(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
