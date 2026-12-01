package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class p2f extends c4 {
    public static final Parcelable.Creator<p2f> CREATOR = new ase((byte) 26);
    public final String a;
    public final zmf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        faf[] fafVarArr = (faf[]) arrayList.toArray(new faf[arrayList.size()]);
    }

    public p2f(java.lang.String r8, defpackage.zmf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2f.<init>(java.lang.String, zmf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.c(parcel, 5, this.d);
        y3f.s(parcel, r);
    }
}
