package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class m3f extends c4 {
    public static final Parcelable.Creator<m3f> CREATOR = new yse((byte) 26);
    public final String a;
    public final ynf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        ebf[] ebfVarArr = (ebf[]) arrayList.toArray(new ebf[arrayList.size()]);
    }

    public m3f(java.lang.String r8, defpackage.ynf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3f.<init>(java.lang.String, ynf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.c(parcel, 5, this.d);
        v4f.s(parcel, r);
    }
}
