package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qbe extends c4 {
    public static final Parcelable.Creator<qbe> CREATOR = new p2e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        q6f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        q6f.s(parcel, r);
    }
}
