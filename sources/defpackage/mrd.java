package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mrd extends c4 {
    public static final Parcelable.Creator<mrd> CREATOR = new ha7((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public mrd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
