package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g5e extends c4 {
    public static final Parcelable.Creator<g5e> CREATOR = new z0e((byte) 20);
    public final int a;
    public final String b;

    public g5e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
