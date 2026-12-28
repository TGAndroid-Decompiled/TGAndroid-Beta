package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cwg extends c4 {
    public static final Parcelable.Creator<cwg> CREATOR = new urg((byte) 20);
    public final int a;
    public final String b;

    public cwg(int i, String str) {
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
