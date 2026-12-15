package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qff extends c4 {
    public static final Parcelable.Creator<qff> CREATOR = new sff((byte) 4);
    public final byte[] a;

    public qff(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
