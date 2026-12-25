package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class md4 implements ir9 {
    public final nl2 a = new nl2((byte) 11);
    public final o14 b;
    public final ma7 c;
    public final int d;
    public final mz e;
    public final LogSessionId f;

    public md4(o14 o14Var, ma7 ma7Var, int i, mz mzVar, LogSessionId logSessionId) {
        this.b = o14Var;
        this.c = ma7Var;
        this.d = i;
        this.e = mzVar;
        this.f = logSessionId;
    }

    @Override
    public final qj0[] b(Handler handler, sd4 sd4Var, sd4 sd4Var2, sd4 sd4Var3, sd4 sd4Var4) {
        ArrayList arrayList = new ArrayList();
        o14 o14Var = this.b;
        boolean z = o14Var.b;
        mz mzVar = this.e;
        nl2 nl2Var = this.a;
        ma7 ma7Var = this.c;
        if (!z) {
            arrayList.add(new bd4(ma7Var, nl2Var, mzVar, this.f));
        }
        if (!o14Var.c) {
            arrayList.add(new dd4(ma7Var, this.d, nl2Var, mzVar, this.f, o14Var.e));
        }
        return (qj0[]) arrayList.toArray(new qj0[0]);
    }

    @Override
    public final void a(qj0 qj0Var) {
    }
}
