package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
public final class r5g extends c4 {
    public static final Parcelable.Creator<r5g> CREATOR = new cqf((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public r5g(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.a = fArr;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.h = i5;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = hkf.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            hkf.s(parcel, r2);
        }
        hkf.k(parcel, 2, this.b, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        hkf.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        hkf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        hkf.s(parcel, r);
    }
}
