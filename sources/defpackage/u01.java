package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class u01 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final cg9 f;

    public u01(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, cg9 cg9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = cg9Var;
    }

    public final vg a(c01 c01Var, b01 b01Var) {
        int i;
        TLRPC.TL_upload_getFile tL_upload_getFile = new TLRPC.TL_upload_getFile();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = c01Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i2 = c01Var.b;
        if (i2 != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i2;
            tL_inputGroupCallStream.video_quality = c01Var.d;
        }
        tL_upload_getFile.location = tL_inputGroupCallStream;
        tL_upload_getFile.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tL_upload_getFile.limit = i;
        return new vg(this, ConnectionsManager.getInstance(this.a).sendRequest(tL_upload_getFile, new t01(this, b01Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(pz0 pz0Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new ht(pz0Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        TL_phone.getGroupCallStreamChannels getgroupcallstreamchannels = new TL_phone.getGroupCallStreamChannels();
        getgroupcallstreamchannels.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(getgroupcallstreamchannels, new o(this, pz0Var, (byte) 29), 2, 2, this.c);
    }
}
