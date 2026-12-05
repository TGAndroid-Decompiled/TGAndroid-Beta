package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rmc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ui6 d = new ui6("VideoInfo", null);
    public static final Parcelable.Creator<rmc> CREATOR = new p2e((byte) 9);

    public rmc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rmc)) {
            return false;
        }
        rmc rmcVar = (rmc) obj;
        if (this.b == rmcVar.b && this.a == rmcVar.a && this.c == rmcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.s(parcel, r);
    }
}
