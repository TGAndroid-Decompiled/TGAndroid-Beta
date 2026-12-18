package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class gif extends c4 {
    public static final Parcelable.Creator<gif> CREATOR = new s7f((byte) 26);
    public final String a;
    public final r2g b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        wpf[] wpfVarArr = (wpf[]) arrayList.toArray(new wpf[arrayList.size()]);
    }

    public gif(java.lang.String r8, defpackage.r2g r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.<init>(java.lang.String, r2g, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.c(parcel, 5, this.d);
        hkf.s(parcel, r);
    }
}
