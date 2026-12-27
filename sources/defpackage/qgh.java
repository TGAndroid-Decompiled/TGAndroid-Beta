package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class qgh extends c4 implements qv9 {
    public static final Parcelable.Creator<qgh> CREATOR = new vbh((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.p(parcel, 2, this.b);
        g6h.m(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
