package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vid extends c4 {
    public static final Parcelable.Creator<vid> CREATOR = new dgd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public vid(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
