package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class ddd extends c4 implements dj9 {
    public static final Parcelable.Creator<ddd> CREATOR = new kbd((byte) 10);
    public final ArrayList a;
    public final String b;

    public ddd(String str, ArrayList arrayList) {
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
        int r = x3f.r(parcel, 20293);
        x3f.n(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.s(parcel, r);
    }
}
