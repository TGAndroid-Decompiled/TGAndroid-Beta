package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fjd extends c4 {
    public static final Parcelable.Creator<fjd> CREATOR = new w47((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public fjd(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
