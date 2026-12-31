package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tih extends e4 {
    public static final Parcelable.Creator<tih> CREATOR = new cch((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public tih(int i, String str, String str2, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = bArr;
        this.d = str2;
    }

    public final String toString() {
        Object valueOf;
        byte[] bArr = this.c;
        if (bArr == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(bArr.length);
        }
        String obj = valueOf.toString();
        StringBuilder sb = new StringBuilder("MessageEventParcelable[");
        sb.append(this.a);
        sb.append(",");
        sb.append(this.b);
        sb.append(", size=");
        return c50.k(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 3, this.b);
        o8i.c(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
