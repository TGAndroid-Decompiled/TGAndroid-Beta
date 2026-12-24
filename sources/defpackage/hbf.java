package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class hbf extends c4 {
    public static final Parcelable.Creator<hbf> CREATOR = new t0f((byte) 26);
    public final String a;
    public final tvf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        yif[] yifVarArr = (yif[]) arrayList.toArray(new yif[arrayList.size()]);
    }

    public hbf(java.lang.String r8, defpackage.tvf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hbf.<init>(java.lang.String, tvf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        ucf.c(parcel, 5, this.d);
        ucf.s(parcel, r);
    }
}
