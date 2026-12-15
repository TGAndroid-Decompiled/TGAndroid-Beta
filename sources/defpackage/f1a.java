package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class f1a extends c4 {
    public static final Parcelable.Creator<f1a> CREATOR = new lxe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.k(parcel, 4, this.c, i);
        long j = this.d;
        q9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        q9f.c(parcel, 6, this.e);
        q9f.s(parcel, r);
        this.c = null;
    }
}
