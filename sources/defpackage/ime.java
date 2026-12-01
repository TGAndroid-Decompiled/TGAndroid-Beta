package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ime extends c4 {
    public static final Parcelable.Creator<ime> CREATOR = new w8e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public ime(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        u3f.l(parcel, 4, this.a);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u3f.s(parcel, r);
    }
}
