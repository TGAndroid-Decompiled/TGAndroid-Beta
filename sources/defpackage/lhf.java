package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lhf extends c4 {
    public static final Parcelable.Creator<lhf> CREATOR = new kbf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public lhf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        v4f.l(parcel, 3, this.c);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.s(parcel, r);
    }
}
