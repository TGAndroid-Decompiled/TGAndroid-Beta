package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class off extends c4 {
    public static final Parcelable.Creator<off> CREATOR = new i9f((byte) 11);
    public final float a;
    public final int b;

    public off(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.s(parcel, r);
    }
}
