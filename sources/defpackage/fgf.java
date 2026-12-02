package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class fgf extends c4 implements tj9 {
    public static final Parcelable.Creator<fgf> CREATOR = new lbf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.p(parcel, 2, this.b);
        w4f.m(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
