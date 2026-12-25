package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
public final class u6g extends c4 {
    public static final Parcelable.Creator<u6g> CREATOR = new grf((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public u6g(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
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
        int r = nlf.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = nlf.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            nlf.s(parcel, r2);
        }
        nlf.k(parcel, 2, this.b, i);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        nlf.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        nlf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        nlf.s(parcel, r);
    }
}
