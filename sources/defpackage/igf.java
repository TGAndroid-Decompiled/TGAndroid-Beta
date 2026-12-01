package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class igf extends c4 {
    public static final Parcelable.Creator<igf> CREATOR = new haf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public igf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        u3f.l(parcel, 3, this.c);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u3f.s(parcel, r);
    }
}
