package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d5f extends c4 {
    public static final Parcelable.Creator<d5f> CREATOR = new oue((byte) 26);
    public final String a;
    public final npf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        tcf[] tcfVarArr = (tcf[]) arrayList.toArray(new tcf[arrayList.size()]);
    }

    public d5f(java.lang.String r8, defpackage.npf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5f.<init>(java.lang.String, npf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.c(parcel, 5, this.d);
        q6f.s(parcel, r);
    }
}
