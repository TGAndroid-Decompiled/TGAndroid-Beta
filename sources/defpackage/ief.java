package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ief extends c4 {
    public static final Parcelable.Creator<ief> CREATOR = new c8f((byte) 11);
    public final float a;
    public final int b;

    public ief(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
