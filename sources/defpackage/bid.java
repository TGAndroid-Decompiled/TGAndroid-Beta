package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class bid extends c4 implements an9 {
    public static final Parcelable.Creator<bid> CREATOR = new igd((byte) 10);
    public final ArrayList a;
    public final String b;

    public bid(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.n(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.s(parcel, r);
    }
}
