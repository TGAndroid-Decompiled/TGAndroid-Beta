package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o2f extends c4 {
    public static final Parcelable.Creator<o2f> CREATOR = new zre((byte) 26);
    public final String a;
    public final ymf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        eaf[] eafVarArr = (eaf[]) arrayList.toArray(new eaf[arrayList.size()]);
    }

    public o2f(java.lang.String r8, defpackage.ymf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2f.<init>(java.lang.String, ymf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.c(parcel, 5, this.d);
        x3f.s(parcel, r);
    }
}
