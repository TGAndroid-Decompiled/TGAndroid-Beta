package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jne extends c4 {
    public static final Parcelable.Creator<jne> CREATOR = new w8e((byte) 27);
    public final int a;
    public final int b;

    public jne(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.s(parcel, r);
    }
}
