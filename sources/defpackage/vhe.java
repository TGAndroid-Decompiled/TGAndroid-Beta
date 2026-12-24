package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vhe extends c4 {
    public static final Parcelable.Creator<vhe> CREATOR = new uhe((byte) 8);
    public final String a;

    public vhe(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.s(parcel, r);
    }
}
