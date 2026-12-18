package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class ic4 implements qq9 {
    public final mk2 a = new mk2((byte) 11);
    public final j04 b;
    public final p97 c;
    public final int d;
    public final my e;
    public final LogSessionId f;

    public ic4(j04 j04Var, p97 p97Var, int i, my myVar, LogSessionId logSessionId) {
        this.b = j04Var;
        this.c = p97Var;
        this.d = i;
        this.e = myVar;
        this.f = logSessionId;
    }

    @Override
    public final qi0[] b(Handler handler, pc4 pc4Var, pc4 pc4Var2, pc4 pc4Var3, pc4 pc4Var4) {
        ArrayList arrayList = new ArrayList();
        j04 j04Var = this.b;
        boolean z = j04Var.b;
        my myVar = this.e;
        mk2 mk2Var = this.a;
        p97 p97Var = this.c;
        if (!z) {
            arrayList.add(new xb4(p97Var, mk2Var, myVar, this.f));
        }
        if (!j04Var.c) {
            arrayList.add(new zb4(p97Var, this.d, mk2Var, myVar, this.f, j04Var.e));
        }
        return (qi0[]) arrayList.toArray(new qi0[0]);
    }

    @Override
    public final void a(qi0 qi0Var) {
    }
}
