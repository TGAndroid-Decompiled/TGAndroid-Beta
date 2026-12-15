package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class l7f extends c4 {
    public static final Parcelable.Creator<l7f> CREATOR = new xwe((byte) 26);
    public final String a;
    public final xrf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        cff[] cffVarArr = (cff[]) arrayList.toArray(new cff[arrayList.size()]);
    }

    public l7f(java.lang.String r8, defpackage.xrf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l7f.<init>(java.lang.String, xrf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.c(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
