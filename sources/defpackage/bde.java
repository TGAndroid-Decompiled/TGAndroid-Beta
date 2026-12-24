package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bde extends c4 {
    public static final Parcelable.Creator<bde> CREATOR = new u8e((byte) 20);
    public final int a;
    public final String b;

    public bde(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
