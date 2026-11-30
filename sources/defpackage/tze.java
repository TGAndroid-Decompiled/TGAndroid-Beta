package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tze extends c4 {
    public static final Parcelable.Creator<tze> CREATOR = new fpe((byte) 26);
    public final String a;
    public final ekf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        k7f[] k7fVarArr = (k7f[]) arrayList.toArray(new k7f[arrayList.size()]);
    }

    public tze(java.lang.String r8, defpackage.ekf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tze.<init>(java.lang.String, ekf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.c(parcel, 5, this.d);
        a1f.s(parcel, r);
    }
}
