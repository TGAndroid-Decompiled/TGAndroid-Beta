package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eng extends e4 {
    public static final Parcelable.Creator<eng> CREATOR = new bng((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public eng(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eng)) {
            return false;
        }
        eng engVar = (eng) obj;
        if (this.a == engVar.a && this.b == engVar.b && this.c == engVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        o8i.s(parcel, r);
    }
}
