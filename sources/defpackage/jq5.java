package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jq5 extends c4 {
    public static final Parcelable.Creator<jq5> CREATOR = new obe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public jq5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
