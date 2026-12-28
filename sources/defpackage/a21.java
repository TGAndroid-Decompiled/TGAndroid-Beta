package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class a21 {
    public final int a;
    public final h4c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final tb9 f;

    public a21(int i, h4c h4cVar, int i2, boolean z, Executor executor, tb9 tb9Var) {
        this.a = i;
        this.b = h4cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = tb9Var;
    }

    public final oi a(h11 h11Var, g11 g11Var) {
        int i;
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.call = this.b;
        tLObject.time_ms = h11Var.c;
        tLObject.scale = 0;
        int i2 = h11Var.b;
        if (i2 != 0) {
            tLObject.flags |= 1;
            tLObject.video_channel = i2;
            tLObject.video_quality = h11Var.d;
        }
        tLMethod.location = tLObject;
        tLMethod.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tLMethod.limit = i;
        return new oi(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new y11(this, g11Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(u01 u01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new tu(u01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n(this, u01Var, (byte) 29), 2, 2, this.c);
    }
}
