package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tsc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ql6 d = new ql6("VideoInfo", null);
    public static final Parcelable.Creator<tsc> CREATOR = new u8e((byte) 9);

    public tsc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tsc)) {
            return false;
        }
        tsc tscVar = (tsc) obj;
        if (this.b == tscVar.b && this.a == tscVar.a && this.c == tscVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        ucf.s(parcel, r);
    }
}
