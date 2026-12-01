package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class l2f extends c4 {
    public static final Parcelable.Creator<l2f> CREATOR = new wre((byte) 26);
    public final String a;
    public final vmf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        baf[] bafVarArr = (baf[]) arrayList.toArray(new baf[arrayList.size()]);
    }

    public l2f(java.lang.String r8, defpackage.vmf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l2f.<init>(java.lang.String, vmf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u3f.c(parcel, 5, this.d);
        u3f.s(parcel, r);
    }
}
