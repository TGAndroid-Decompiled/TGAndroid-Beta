package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class r8a extends c4 {
    public static final Parcelable.Creator<r8a> CREATOR = new s7f((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.k(parcel, 4, this.c, i);
        long j = this.d;
        hkf.q(parcel, 5, 8);
        parcel.writeLong(j);
        hkf.c(parcel, 6, this.e);
        hkf.s(parcel, r);
        this.c = null;
    }
}
