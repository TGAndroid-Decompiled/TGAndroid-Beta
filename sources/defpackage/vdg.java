package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vdg extends e4 {
    public static final Parcelable.Creator<vdg> CREATOR = new a17((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public vdg(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
