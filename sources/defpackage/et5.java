package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class et5 extends c4 {
    public static final Parcelable.Creator<et5> CREATOR = new uhe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public et5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
