package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pfg extends c4 {
    public static final Parcelable.Creator<pfg> CREATOR = new mfg((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public pfg(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pfg)) {
            return false;
        }
        pfg pfgVar = (pfg) obj;
        if (this.a == pfgVar.a && this.b == pfgVar.b && this.c == pfgVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        n0i.s(parcel, r);
    }
}
