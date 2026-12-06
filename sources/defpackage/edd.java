package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class edd extends c4 {
    public static final Parcelable.Creator<edd> CREATOR = new a27((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public edd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
