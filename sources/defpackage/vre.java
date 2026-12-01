package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vre extends c4 {
    public static final Parcelable.Creator<vre> CREATOR = new wre((byte) 6);
    public final byte[] a;

    public vre(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
