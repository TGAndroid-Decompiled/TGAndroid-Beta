package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qw5 extends c4 {
    public static final Parcelable.Creator<qw5> CREATOR = new ydf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        r7f.s(parcel, r);
    }
}
