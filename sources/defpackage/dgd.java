package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dgd extends c4 {
    public static final Parcelable.Creator<dgd> CREATOR = new vkd((byte) 13);
    public final String a;

    public dgd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
