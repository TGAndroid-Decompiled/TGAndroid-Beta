package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g2e extends c4 {
    public static final Parcelable.Creator<g2e> CREATOR = new d2e((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public g2e(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2e)) {
            return false;
        }
        g2e g2eVar = (g2e) obj;
        if (this.a == g2eVar.a && this.b == g2eVar.b && this.c == g2eVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        umf.s(parcel, r);
    }
}
