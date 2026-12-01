package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ev6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final bg0 d;

    public ev6(bg0 bg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = bg0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bg0 bg0Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new v61((nv6) bg0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                gl.d3(new v61((fg7) bg0Var, tLObject, this.b, this.c, (byte) 5));
                return;
        }
    }
}
