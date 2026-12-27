package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class fd4 {
    public final Context a;
    public final om0 b;
    public final ri3 c;
    public final LogSessionId d;
    public final ozb e;

    public fd4(Context context, om0 om0Var, LogSessionId logSessionId) {
        this.a = context;
        this.b = om0Var;
        vi3 vi3Var = new vi3();
        vi3Var.G = true;
        vi3Var.N = false;
        this.c = new ri3(new wi3(vi3Var));
        this.d = logSessionId;
        this.e = new d70((byte) 3);
    }
}
