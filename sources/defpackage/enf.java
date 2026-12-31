package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class enf extends e4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ii6 d = new ii6("VideoInfo", null);
    public static final Parcelable.Creator<enf> CREATOR = new d3h((byte) 9);

    public enf(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enf)) {
            return false;
        }
        enf enfVar = (enf) obj;
        if (this.b == enfVar.b && this.a == enfVar.a && this.c == enfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
