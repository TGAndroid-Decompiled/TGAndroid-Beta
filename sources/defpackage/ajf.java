package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ajf extends c4 {
    public static final Parcelable.Creator<ajf> CREATOR = new zcf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public ajf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        q6f.l(parcel, 3, this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
