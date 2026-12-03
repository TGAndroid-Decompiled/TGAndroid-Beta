package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pge extends c4 {
    public static final Parcelable.Creator<pge> CREATOR = new y9e((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public pge(int i, String str, String str2, byte[] bArr) {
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
        return a10.k(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 3, this.b);
        v4f.c(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.s(parcel, r);
    }
}
