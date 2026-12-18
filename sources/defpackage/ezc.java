package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ezc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final jq6 d = new jq6("VideoInfo", null);
    public static final Parcelable.Creator<ezc> CREATOR = new rfe((byte) 9);

    public ezc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ezc)) {
            return false;
        }
        ezc ezcVar = (ezc) obj;
        if (this.b == ezcVar.b && this.a == ezcVar.a && this.c == ezcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
