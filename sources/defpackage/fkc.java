package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fkc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ph6 d = new ph6("VideoInfo", null);
    public static final Parcelable.Creator<fkc> CREATOR = new zzd((byte) 9);

    public fkc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fkc)) {
            return false;
        }
        fkc fkcVar = (fkc) obj;
        if (this.b == fkcVar.b && this.a == fkcVar.a && this.c == fkcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
