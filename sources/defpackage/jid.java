package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jid extends c4 {
    public static final Parcelable.Creator<jid> CREATOR = new lhd((byte) 7);
    public final String a;

    public jid(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jid)) {
            return false;
        }
        return fye.a(this.a, ((jid) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
