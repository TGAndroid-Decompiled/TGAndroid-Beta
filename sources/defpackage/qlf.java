package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qlf implements xh9 {
    public final String[] a;

    @Override
    public final void accept(Object obj, Object obj2) {
        duh duhVar = new duh((TaskCompletionSource) obj2, (byte) 1);
        w9g w9gVar = (w9g) ((g7i) obj).k();
        Parcel R = w9gVar.R();
        pig.d(R, duhVar);
        R.writeStringArray(this.a);
        w9gVar.W(R, 6);
    }

    public qlf(String[] strArr) {
        this.a = strArr;
    }
}
