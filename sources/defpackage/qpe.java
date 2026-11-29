package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qpe extends c4 {
    public static final Parcelable.Creator<qpe> CREATOR = new rpe((byte) 6);
    public final byte[] a;

    public qpe(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
