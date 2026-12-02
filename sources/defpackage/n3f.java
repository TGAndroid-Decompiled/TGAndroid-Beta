package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class n3f extends c4 {
    public static final Parcelable.Creator<n3f> CREATOR = new zse((byte) 26);
    public final String a;
    public final znf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        fbf[] fbfVarArr = (fbf[]) arrayList.toArray(new fbf[arrayList.size()]);
    }

    public n3f(java.lang.String r8, defpackage.znf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n3f.<init>(java.lang.String, znf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.c(parcel, 5, this.d);
        w4f.s(parcel, r);
    }
}
