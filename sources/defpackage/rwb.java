package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rwb extends c4 {
    public static final Parcelable.Creator<rwb> CREATOR = new zgd((byte) 9);
    public final pwb a;
    public final String b;

    static {
        new rwb("supported", null);
        new rwb("not-supported", null);
    }

    public rwb(String str, String str2) {
        vye.h(str);
        try {
            this.a = pwb.a(str);
            this.b = str2;
        } catch (qwb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rwb)) {
            return false;
        }
        rwb rwbVar = (rwb) obj;
        if (!w7f.a(this.a, rwbVar.a) || !w7f.a(this.b, rwbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a.a);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
