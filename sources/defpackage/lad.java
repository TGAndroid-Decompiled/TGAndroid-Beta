package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lad extends c4 {
    public static final Parcelable.Creator<lad> CREATOR = new p07((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public lad(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
