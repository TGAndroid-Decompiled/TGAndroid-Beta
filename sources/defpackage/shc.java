package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class shc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final mf6 d = new mf6("VideoInfo", null);
    public static final Parcelable.Creator<shc> CREATOR = new exd((byte) 9);

    public shc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shc)) {
            return false;
        }
        shc shcVar = (shc) obj;
        if (this.b == shcVar.b && this.a == shcVar.a && this.c == shcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
