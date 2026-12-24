package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tkf extends c4 {
    public static final Parcelable.Creator<tkf> CREATOR = new faf((byte) 26);
    public final String a;
    public final d5g b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        jsf[] jsfVarArr = (jsf[]) arrayList.toArray(new jsf[arrayList.size()]);
    }

    public tkf(java.lang.String r8, defpackage.d5g r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tkf.<init>(java.lang.String, d5g, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.k(parcel, 3, this.b, i);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.c(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
