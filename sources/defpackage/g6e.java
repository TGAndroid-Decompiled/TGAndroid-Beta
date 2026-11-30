package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g6e extends c4 {
    public static final Parcelable.Creator<g6e> CREATOR = new xyd((byte) 28);
    public final int a;
    public final String b;

    public g6e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
