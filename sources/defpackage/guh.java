package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class guh extends c4 {
    public static final Parcelable.Creator<guh> CREATOR = new sjh((byte) 26);
    public final String a;
    public final rei b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        x1i[] x1iVarArr = (x1i[]) arrayList.toArray(new x1i[arrayList.size()]);
    }

    public guh(java.lang.String r8, defpackage.rei r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guh.<init>(java.lang.String, rei, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.c(parcel, 5, this.d);
        wwh.s(parcel, r);
    }
}
