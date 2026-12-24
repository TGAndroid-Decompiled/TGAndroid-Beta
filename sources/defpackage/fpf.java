package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fpf extends c4 {
    public static final Parcelable.Creator<fpf> CREATOR = new ejf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public fpf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        ucf.l(parcel, 3, this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.s(parcel, r);
    }
}
