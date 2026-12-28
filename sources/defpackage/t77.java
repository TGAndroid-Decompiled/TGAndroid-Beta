package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class t77 implements Runnable {
    public final tub a;
    public final String b;
    public final long c;
    public final ArrayList d;
    public final xo6 e;
    public final gj7 f;
    public final x77 h;

    public t77(x77 x77Var, tub tubVar, String str, long j, ArrayList arrayList, xo6 xo6Var, gj7 gj7Var) {
        this.h = x77Var;
        this.a = tubVar;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = xo6Var;
        this.f = gj7Var;
    }

    @Override
    public final void run() {
        x77 x77Var = this.h;
        if (x77Var.I != this) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gj7.k1(this.a);
        tLMethod.limit = 20;
        tLMethod.offset = 0;
        ?? tLObject = new TLObject();
        int i = tLObject.flags;
        tLObject.flags = i | 1;
        tLObject.q = this.b;
        long j = this.c;
        if (j != 0) {
            tLObject.flags = i | 3;
            tLObject.top_msg_id = (int) j;
        }
        tLMethod.filter = tLObject;
        int i2 = x77Var.m0 + 1;
        x77Var.m0 = i2;
        x77Var.n0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(tLMethod, new vv0(this, i2, this.d, this.e, this.f, (byte) 8));
    }
}
