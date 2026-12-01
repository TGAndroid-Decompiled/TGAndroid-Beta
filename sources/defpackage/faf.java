package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class faf extends c4 {
    public static final Parcelable.Creator<faf> CREATOR = new haf((byte) 4);
    public final byte[] a;

    public faf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.c(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
