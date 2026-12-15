package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ebe extends c4 {
    public static final Parcelable.Creator<ebe> CREATOR = new y4e((byte) 25);
    public final int a;
    public final String b;

    public ebe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
