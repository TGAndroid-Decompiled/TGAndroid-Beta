package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class clc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ii6 d = new ii6("VideoInfo", null);
    public static final Parcelable.Creator<clc> CREATOR = new z0e((byte) 9);

    public clc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof clc)) {
            return false;
        }
        clc clcVar = (clc) obj;
        if (this.b == clcVar.b && this.a == clcVar.a && this.c == clcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
