package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class i0a extends c4 {
    public static final Parcelable.Creator<i0a> CREATOR = new sjh((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.k(parcel, 4, this.c, i);
        long j = this.d;
        wwh.q(parcel, 5, 8);
        parcel.writeLong(j);
        wwh.c(parcel, 6, this.e);
        wwh.s(parcel, r);
        this.c = null;
    }
}
