package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class i86 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final long d;
    public final Object e;

    public i86(int i, long j, cqc cqcVar, boolean z) {
        this.b = z;
        this.c = i;
        this.d = j;
        this.e = cqcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                bm.g3(new kq3((LaunchActivity) obj, tLObject, this.c, this.d, this.b));
                return;
            default:
                bm.g3(new kq3(tL_error, this.b, this.c, this.d, (cqc) obj));
                return;
        }
    }

    public i86(LaunchActivity launchActivity, int i, long j, boolean z) {
        this.e = launchActivity;
        this.c = i;
        this.d = j;
        this.b = z;
    }
}
