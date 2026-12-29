package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kpf implements pj9 {
    public final String[] a;

    @Override
    public final void accept(Object obj, Object obj2) {
        xxh xxhVar = new xxh((TaskCompletionSource) obj2, (byte) 1);
        qdg qdgVar = (qdg) ((zai) obj).k();
        Parcel R = qdgVar.R();
        jmg.d(R, xxhVar);
        R.writeStringArray(this.a);
        qdgVar.W(R, 6);
    }

    public kpf(String[] strArr) {
        this.a = strArr;
    }
}
