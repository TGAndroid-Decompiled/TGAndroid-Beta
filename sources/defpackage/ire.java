package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ire extends c4 {
    public static final Parcelable.Creator<ire> CREATOR = new hie((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        umf.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeFloat(f);
        umf.s(parcel, r);
    }
}
