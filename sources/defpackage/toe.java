package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class toe extends c4 {
    public static final Parcelable.Creator<toe> CREATOR = new rfe((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        hkf.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        hkf.q(parcel, 7, 4);
        parcel.writeFloat(f);
        hkf.s(parcel, r);
    }
}
