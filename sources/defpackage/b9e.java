package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b9e extends c4 {
    public static final Parcelable.Creator<b9e> CREATOR = new zzd((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        x3f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        x3f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        x3f.s(parcel, r);
    }
}
