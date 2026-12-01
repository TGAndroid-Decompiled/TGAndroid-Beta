package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ikc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final oh6 d = new oh6("VideoInfo", null);
    public static final Parcelable.Creator<ikc> CREATOR = new a0e((byte) 9);

    public ikc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ikc)) {
            return false;
        }
        ikc ikcVar = (ikc) obj;
        if (this.b == ikcVar.b && this.a == ikcVar.a && this.c == ikcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
