package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qkd extends c4 {
    public static final Parcelable.Creator<qkd> CREATOR = new rid((byte) 18);
    public final String a;

    public qkd(String str) {
        o5f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qkd)) {
            return false;
        }
        return this.a.equals(((qkd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
