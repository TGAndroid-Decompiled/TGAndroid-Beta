package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ev7 extends c4 {
    public static final Parcelable.Creator<ev7> CREATOR = new pvf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public ev7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.l(parcel, 4, this.c);
        o9f.s(parcel, r);
    }
}
