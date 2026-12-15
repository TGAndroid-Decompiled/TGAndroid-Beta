package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uff extends c4 {
    public static final Parcelable.Creator<uff> CREATOR = new wff((byte) 4);
    public final byte[] a;

    public uff(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
