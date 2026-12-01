package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class edd extends c4 implements dj9 {
    public static final Parcelable.Creator<edd> CREATOR = new lbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public edd(String str, ArrayList arrayList) {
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
        int r = y3f.r(parcel, 20293);
        y3f.n(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
