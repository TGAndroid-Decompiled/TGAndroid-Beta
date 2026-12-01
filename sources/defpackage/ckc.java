package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ckc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final oh6 d = new oh6("VideoInfo", null);
    public static final Parcelable.Creator<ckc> CREATOR = new wzd((byte) 9);

    public ckc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckc)) {
            return false;
        }
        ckc ckcVar = (ckc) obj;
        if (this.b == ckcVar.b && this.a == ckcVar.a && this.c == ckcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
