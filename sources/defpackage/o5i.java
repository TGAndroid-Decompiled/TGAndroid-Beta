package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class o5i extends e4 {
    public static final Parcelable.Creator<o5i> CREATOR = new avh((byte) 26);
    public final String a;
    public final wpi b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        edi[] ediVarArr = (edi[]) arrayList.toArray(new edi[arrayList.size()]);
    }

    public o5i(java.lang.String r8, defpackage.wpi r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5i.<init>(java.lang.String, wpi, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.c(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
