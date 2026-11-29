package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dic extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final hg6 d = new hg6("VideoInfo", null);
    public static final Parcelable.Creator<dic> CREATOR = new rxd((byte) 9);

    public dic(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dic)) {
            return false;
        }
        dic dicVar = (dic) obj;
        if (this.b == dicVar.b && this.a == dicVar.a && this.c == dicVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
