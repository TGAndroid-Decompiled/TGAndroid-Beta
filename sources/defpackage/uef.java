package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class uef extends c4 implements qv9 {
    public static final Parcelable.Creator<uef> CREATOR = new bdf((byte) 10);
    public final ArrayList a;
    public final String b;

    public uef(String str, ArrayList arrayList) {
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
        int r = g6h.r(parcel, 20293);
        g6h.n(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
