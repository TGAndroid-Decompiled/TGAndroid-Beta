package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nlf extends c4 {
    public static final Parcelable.Creator<nlf> CREATOR = new klf((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public nlf(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlf)) {
            return false;
        }
        nlf nlfVar = (nlf) obj;
        if (this.a == nlfVar.a && this.b == nlfVar.b && this.c == nlfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        g6h.s(parcel, r);
    }
}
