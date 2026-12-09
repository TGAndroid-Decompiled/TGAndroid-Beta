package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dje extends c4 {
    public static final Parcelable.Creator<dje> CREATOR = new mce((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public dje(int i, String str, String str2, byte[] bArr) {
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
        return k10.k(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 3, this.b);
        r7f.c(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
