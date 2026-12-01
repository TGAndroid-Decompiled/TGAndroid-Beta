package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kad extends c4 {
    public static final Parcelable.Creator<kad> CREATOR = new q07((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public kad(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
