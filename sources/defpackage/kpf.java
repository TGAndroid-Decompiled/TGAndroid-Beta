package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kpf extends c4 {
    public static final Parcelable.Creator<kpf> CREATOR = new ejf((byte) 11);
    public final float a;
    public final int b;

    public kpf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
