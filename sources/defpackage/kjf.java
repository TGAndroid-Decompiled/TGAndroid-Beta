package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class kjf extends c4 {
    public static final Parcelable.Creator<kjf> CREATOR = new w8f((byte) 26);
    public final String a;
    public final u3g b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        arf[] arfVarArr = (arf[]) arrayList.toArray(new arf[arrayList.size()]);
    }

    public kjf(java.lang.String r8, defpackage.u3g r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjf.<init>(java.lang.String, u3g, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.c(parcel, 5, this.d);
        nlf.s(parcel, r);
    }
}
