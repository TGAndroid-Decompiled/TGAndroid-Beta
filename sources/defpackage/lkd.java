package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lkd extends c4 {
    public static final Parcelable.Creator<lkd> CREATOR = new shd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public lkd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
