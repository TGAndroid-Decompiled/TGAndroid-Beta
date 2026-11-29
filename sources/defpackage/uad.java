package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class uad extends c4 implements ch9 {
    public static final Parcelable.Creator<uad> CREATOR = new b9d((byte) 10);
    public final ArrayList a;
    public final String b;

    public uad(String str, ArrayList arrayList) {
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
        int r = m1f.r(parcel, 20293);
        m1f.n(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.s(parcel, r);
    }
}
