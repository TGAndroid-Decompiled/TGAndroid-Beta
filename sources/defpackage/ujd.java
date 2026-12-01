package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ujd extends c4 {
    public static final Parcelable.Creator<ujd> CREATOR = new rjd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ujd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ujd)) {
            return false;
        }
        ujd ujdVar = (ujd) obj;
        if (this.a == ujdVar.a && this.b == ujdVar.b && this.c == ujdVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        u3f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        u3f.s(parcel, r);
    }
}
