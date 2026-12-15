package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class v7f extends c4 {
    public static final Parcelable.Creator<v7f> CREATOR = new hxe((byte) 26);
    public final String a;
    public final hsf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        mff[] mffVarArr = (mff[]) arrayList.toArray(new mff[arrayList.size()]);
    }

    public v7f(java.lang.String r8, defpackage.hsf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v7f.<init>(java.lang.String, hsf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.c(parcel, 5, this.d);
        m9f.s(parcel, r);
    }
}
