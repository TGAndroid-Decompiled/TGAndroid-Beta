package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class s5f extends c4 {
    public static final Parcelable.Creator<s5f> CREATOR = new eve((byte) 26);
    public final String a;
    public final eqf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        kdf[] kdfVarArr = (kdf[]) arrayList.toArray(new kdf[arrayList.size()]);
    }

    public s5f(java.lang.String r8, defpackage.eqf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s5f.<init>(java.lang.String, eqf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.c(parcel, 5, this.d);
        i7f.s(parcel, r);
    }
}
