package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a9e extends c4 {
    public static final Parcelable.Creator<a9e> CREATOR = new u2e((byte) 25);
    public final int a;
    public final String b;

    public a9e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
