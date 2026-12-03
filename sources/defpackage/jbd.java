package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jbd extends c4 {
    public static final Parcelable.Creator<jbd> CREATOR = new i17((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public jbd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
