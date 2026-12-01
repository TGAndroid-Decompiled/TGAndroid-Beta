package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m7c extends c4 {
    public static final Parcelable.Creator<m7c> CREATOR = new bfd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        int i2 = this.a;
        u3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        u3f.l(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        u3f.s(parcel, r);
    }
}
