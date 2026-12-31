package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q11 {
    public final int a;
    public final c2c b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final s09 f;

    public q11(int i, c2c c2cVar, int i2, boolean z, Executor executor, s09 s09Var) {
        this.a = i;
        this.b = c2cVar;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = s09Var;
    }

    public final qi a(x01 x01Var, w01 w01Var) {
        int i;
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.call = this.b;
        tLObject.time_ms = x01Var.c;
        tLObject.scale = 0;
        int i2 = x01Var.b;
        if (i2 != 0) {
            tLObject.flags |= 1;
            tLObject.video_channel = i2;
            tLObject.video_quality = x01Var.d;
        }
        tLMethod.location = tLObject;
        tLMethod.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tLMethod.limit = i;
        return new qi(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new o11(this, w01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(k01 k01Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new uu(k01Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n(this, k01Var, (byte) 29), 2, 2, this.c);
    }
}
