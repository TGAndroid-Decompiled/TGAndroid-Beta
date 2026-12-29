package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ayh extends c4 {
    public static final Parcelable.Creator<ayh> CREATOR = new mnh((byte) 26);
    public final String a;
    public final lii b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        q5i[] q5iVarArr = (q5i[]) arrayList.toArray(new q5i[arrayList.size()]);
    }

    public ayh(java.lang.String r8, defpackage.lii r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayh.<init>(java.lang.String, lii, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.c(parcel, 5, this.d);
        n0i.s(parcel, r);
    }
}
