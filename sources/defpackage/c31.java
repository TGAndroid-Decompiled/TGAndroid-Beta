package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class c31 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final ui9 f;

    public c31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, ui9 ui9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = ui9Var;
    }

    public final qi a(j21 j21Var, i21 i21Var) {
        int i;
        ?? tLMethod = new TLMethod();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = j21Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i2 = j21Var.b;
        if (i2 != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i2;
            tL_inputGroupCallStream.video_quality = j21Var.d;
        }
        tLMethod.location = tL_inputGroupCallStream;
        tLMethod.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tLMethod.limit = i;
        return new qi(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new a31(this, i21Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(w11 w11Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new hv(w11Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n(this, w11Var, (byte) 29), 2, 2, this.c);
    }
}
