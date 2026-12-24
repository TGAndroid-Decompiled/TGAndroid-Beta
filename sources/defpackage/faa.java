package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class faa extends c4 {
    public static final Parcelable.Creator<faa> CREATOR = new faf((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.k(parcel, 3, this.b, i);
        umf.k(parcel, 4, this.c, i);
        long j = this.d;
        umf.q(parcel, 5, 8);
        parcel.writeLong(j);
        umf.c(parcel, 6, this.e);
        umf.s(parcel, r);
        this.c = null;
    }
}
