package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k8i extends c4 {
    public static final Parcelable.Creator<k8i> CREATOR = new d2i((byte) 11);
    public final float a;
    public final int b;

    public k8i(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.s(parcel, r);
    }
}
