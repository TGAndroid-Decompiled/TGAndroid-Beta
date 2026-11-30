package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h9d extends c4 {
    public static final Parcelable.Creator<h9d> CREATOR = new rz6((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public h9d(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
