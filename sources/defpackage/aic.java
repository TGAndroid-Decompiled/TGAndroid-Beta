package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aic extends c4 {
    public static final Parcelable.Creator<aic> CREATOR = new ujd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public aic(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aic)) {
            return false;
        }
        aic aicVar = (aic) obj;
        if (this.a != aicVar.a || this.b != aicVar.b || this.c != aicVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
