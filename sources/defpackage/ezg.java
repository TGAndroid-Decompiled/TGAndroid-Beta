package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ezg extends c4 {
    public static final Parcelable.Creator<ezg> CREATOR = new urg((byte) 28);
    public final int a;
    public final String b;

    public ezg(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
