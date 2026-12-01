package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dic extends c4 {
    public static final Parcelable.Creator<dic> CREATOR = new vjd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public dic(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dic)) {
            return false;
        }
        dic dicVar = (dic) obj;
        if (this.a != dicVar.a || this.b != dicVar.b || this.c != dicVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
