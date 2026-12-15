package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oke extends c4 {
    public static final Parcelable.Creator<oke> CREATOR = new xde((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public oke(int i, String str, String str2, byte[] bArr) {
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
        return o40.l(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 3, this.b);
        c9f.c(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
