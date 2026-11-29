package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s6e extends c4 {
    public static final Parcelable.Creator<s6e> CREATOR = new rxd((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        m1f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        m1f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        m1f.s(parcel, r);
    }
}
