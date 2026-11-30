package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class m1f extends c4 {
    public static final Parcelable.Creator<m1f> CREATOR = new xqe((byte) 26);
    public final String a;
    public final wlf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        c9f[] c9fVarArr = (c9f[]) arrayList.toArray(new c9f[arrayList.size()]);
    }

    public m1f(java.lang.String r8, defpackage.wlf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1f.<init>(java.lang.String, wlf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.c(parcel, 5, this.d);
        u2f.s(parcel, r);
    }
}
