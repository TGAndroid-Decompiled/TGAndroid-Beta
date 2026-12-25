package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i3f extends c4 {
    public static final Parcelable.Creator<i3f> CREATOR = new xpe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public i3f(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        nlf.l(parcel, 4, this.a);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
