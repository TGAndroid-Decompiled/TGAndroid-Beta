package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class use extends c4 {
    public static final Parcelable.Creator<use> CREATOR = new hee((byte) 27);
    public final int a;
    public final int b;

    public use(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
