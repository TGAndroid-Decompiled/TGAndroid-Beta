package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class iad extends c4 implements sg9 {
    public static final Parcelable.Creator<iad> CREATOR = new p8d((byte) 10);
    public final ArrayList a;
    public final String b;

    public iad(String str, ArrayList arrayList) {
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
        int r = a1f.r(parcel, 20293);
        a1f.n(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.s(parcel, r);
    }
}
