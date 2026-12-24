package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class md4 {
    public final Context a;
    public final j73 b;
    public final aj3 c;
    public final LogSessionId d;
    public final vzb e;

    public md4(Context context, j73 j73Var, LogSessionId logSessionId) {
        this.a = context;
        this.b = j73Var;
        ej3 ej3Var = new ej3();
        ej3Var.G = true;
        ej3Var.N = false;
        this.c = new aj3(new fj3(ej3Var));
        this.d = logSessionId;
        this.e = new f70((byte) 3);
    }
}
