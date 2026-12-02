package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g7e extends c4 {
    public static final Parcelable.Creator<g7e> CREATOR = new a1e((byte) 25);
    public final int a;
    public final String b;

    public g7e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
