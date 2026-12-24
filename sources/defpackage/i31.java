package defpackage;

import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamChannels;
import org.telegram.tlgen.TLMethod_upload_getFile;
public final class i31 {
    public final int a;
    public final TLRPC.InputGroupCall b;
    public final int c;
    public final boolean d;
    public final Executor e;
    public final jk9 f;

    public i31(int i, TLRPC.InputGroupCall inputGroupCall, int i2, boolean z, Executor executor, jk9 jk9Var) {
        this.a = i;
        this.b = inputGroupCall;
        this.c = i2;
        this.d = z;
        this.e = executor;
        this.f = jk9Var;
    }

    public final ri a(p21 p21Var, o21 o21Var) {
        int i;
        TLMethod_upload_getFile tLMethod_upload_getFile = new TLMethod_upload_getFile();
        TLRPC.TL_inputGroupCallStream tL_inputGroupCallStream = new TLRPC.TL_inputGroupCallStream();
        tL_inputGroupCallStream.call = this.b;
        tL_inputGroupCallStream.time_ms = p21Var.c;
        tL_inputGroupCallStream.scale = 0;
        int i2 = p21Var.b;
        if (i2 != 0) {
            tL_inputGroupCallStream.flags |= 1;
            tL_inputGroupCallStream.video_channel = i2;
            tL_inputGroupCallStream.video_quality = p21Var.d;
        }
        tLMethod_upload_getFile.location = tL_inputGroupCallStream;
        tLMethod_upload_getFile.offset = 0L;
        if (i2 != 0) {
            i = 524288;
        } else {
            i = 131072;
        }
        tLMethod_upload_getFile.limit = i;
        return new ri(this, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_upload_getFile, new g31(this, o21Var, (byte) 0), 2, 2, this.c), (byte) 2);
    }

    public final void b(c21 c21Var) {
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            this.e.execute(new jv(c21Var, ConnectionsManager.getInstance(i).getCurrentTimeMillis(), (byte) 4));
            return;
        }
        TLMethod_phone_getGroupCallStreamChannels tLMethod_phone_getGroupCallStreamChannels = new TLMethod_phone_getGroupCallStreamChannels();
        tLMethod_phone_getGroupCallStreamChannels.call = this.b;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCallStreamChannels, new n(this, c21Var, (byte) 29), 2, 2, this.c);
    }
}
