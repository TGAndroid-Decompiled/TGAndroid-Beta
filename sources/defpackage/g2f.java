package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g2f extends c4 {
    public static final Parcelable.Creator<g2f> CREATOR = new wre((byte) 20);
    public final byte[] a;

    public g2f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
