package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b6f extends c4 {
    public static final Parcelable.Creator<b6f> CREATOR = new mve((byte) 26);
    public final String a;
    public final mqf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        sdf[] sdfVarArr = (sdf[]) arrayList.toArray(new sdf[arrayList.size()]);
    }

    public b6f(java.lang.String r8, defpackage.mqf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b6f.<init>(java.lang.String, mqf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.c(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
