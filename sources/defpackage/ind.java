package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ind extends c4 {
    public static final Parcelable.Creator<ind> CREATOR = new qkd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public ind(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q9f.s(parcel, r);
    }
}
