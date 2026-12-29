package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f6g extends c4 {
    public static final Parcelable.Creator<f6g> CREATOR = new y47((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public f6g(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
