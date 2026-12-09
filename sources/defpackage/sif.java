package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class sif extends c4 implements em9 {
    public static final Parcelable.Creator<sif> CREATOR = new ydf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.p(parcel, 2, this.b);
        r7f.m(parcel, 3, this.c);
        r7f.s(parcel, r);
    }
}
