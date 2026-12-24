package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class kxf extends c4 implements vv9 {
    public static final Parcelable.Creator<kxf> CREATOR = new psf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.p(parcel, 2, this.b);
        umf.m(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
