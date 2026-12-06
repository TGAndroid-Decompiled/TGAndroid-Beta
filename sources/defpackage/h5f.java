package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class h5f extends c4 {
    public static final Parcelable.Creator<h5f> CREATOR = new tue((byte) 26);
    public final String a;
    public final tpf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        zcf[] zcfVarArr = (zcf[]) arrayList.toArray(new zcf[arrayList.size()]);
    }

    public h5f(java.lang.String r8, defpackage.tpf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5f.<init>(java.lang.String, tpf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.c(parcel, 5, this.d);
        u6f.s(parcel, r);
    }
}
