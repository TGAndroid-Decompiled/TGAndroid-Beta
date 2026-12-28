package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class q94 {
    public final Context a;
    public final d43 b;
    public final wf3 c;
    public final LogSessionId d;
    public final qnb e;

    public q94(Context context, d43 d43Var, LogSessionId logSessionId) {
        this.a = context;
        this.b = d43Var;
        ag3 ag3Var = new ag3();
        ag3Var.G = true;
        ag3Var.N = false;
        this.c = new wf3(new bg3(ag3Var));
        this.d = logSessionId;
        this.e = new o60((byte) 3);
    }
}
