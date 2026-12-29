package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class b21 {
    public final int a;
    public final y6c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final o79 f;

    public b21(int i, y6c y6cVar, int i2, boolean z, Executor executor, o79 o79Var) {
        this.a = i;
        this.b = y6cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = o79Var;
    }

    public final oi a(i11 i11Var, h11 h11Var) {
        int i;
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.call = this.b;
        tLObject.time_ms = i11Var.c;
        tLObject.scale = 0;
        int i2 = i11Var.b;
        if (i2 != 0) {
            tLObject.flags |= 1;
            tLObject.video_channel = i2;
            tLObject.video_quality = i11Var.d;
        }
        tLMethod.location = tLObject;
        tLMethod.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tLMethod.limit = i;
        return new oi(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new z11(this, h11Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(v01 v01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new tu(v01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n(this, v01Var, (byte) 29), 2, 2, this.c);
    }
}
