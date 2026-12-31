package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nxf implements fe9 {
    public final String[] a;

    public nxf(fd4 fd4Var, String[] strArr) {
        this.a = strArr;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        l5i l5iVar = new l5i((TaskCompletionSource) obj2, (byte) 1);
        flg flgVar = (flg) ((mii) obj).k();
        Parcel R = flgVar.R();
        ytg.d(R, l5iVar);
        R.writeStringArray(this.a);
        flgVar.W(R, 6);
    }

    public nxf(String[] strArr) {
        this.a = strArr;
    }
}
