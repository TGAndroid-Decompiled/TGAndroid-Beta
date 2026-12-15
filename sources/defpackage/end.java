package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class end extends c4 {
    public static final Parcelable.Creator<end> CREATOR = new mkd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public end(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }
}
