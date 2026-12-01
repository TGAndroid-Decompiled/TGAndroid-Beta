package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class had extends c4 {
    public static final Parcelable.Creator<had> CREATOR = new p07((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public had(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.l(parcel, 2, this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
