package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class f0f extends c4 {
    public static final Parcelable.Creator<f0f> CREATOR = new rpe((byte) 26);
    public final String a;
    public final qkf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        w7f[] w7fVarArr = (w7f[]) arrayList.toArray(new w7f[arrayList.size()]);
    }

    public f0f(java.lang.String r8, defpackage.qkf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f0f.<init>(java.lang.String, qkf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.c(parcel, 5, this.d);
        m1f.s(parcel, r);
    }
}
