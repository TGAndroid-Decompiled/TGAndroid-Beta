package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fbf extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final el6 d = new el6("VideoInfo", null);
    public static final Parcelable.Creator<fbf> CREATOR = new urg((byte) 9);

    public fbf(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbf)) {
            return false;
        }
        fbf fbfVar = (fbf) obj;
        if (this.b == fbfVar.b && this.a == fbfVar.a && this.c == fbfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
