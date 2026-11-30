package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class ou9 extends c4 {
    public static final Parcelable.Creator<ou9> CREATOR = new fpe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.k(parcel, 4, this.c, i);
        long j = this.d;
        a1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        a1f.c(parcel, 6, this.e);
        a1f.s(parcel, r);
        this.c = null;
    }
}
