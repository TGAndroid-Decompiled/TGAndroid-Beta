package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fpe extends c4 {
    public static final Parcelable.Creator<fpe> CREATOR = new tbe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public fpe(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        u6f.l(parcel, 4, this.a);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
