package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dhg extends c4 {
    public static final Parcelable.Creator<dhg> CREATOR = new mag((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public dhg(int i, String str, String str2, byte[] bArr) {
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
        return w50.k(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 3, this.b);
        g6h.c(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
