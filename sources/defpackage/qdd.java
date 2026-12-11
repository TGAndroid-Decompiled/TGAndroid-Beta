package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qdd extends c4 {
    public static final Parcelable.Creator<qdd> CREATOR = new s27((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public qdd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.l(parcel, 2, this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
