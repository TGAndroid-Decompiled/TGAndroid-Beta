package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class hz9 extends c4 {
    public static final Parcelable.Creator<hz9> CREATOR = new tue((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.k(parcel, 4, this.c, i);
        long j = this.d;
        u6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        u6f.c(parcel, 6, this.e);
        u6f.s(parcel, r);
        this.c = null;
    }
}
