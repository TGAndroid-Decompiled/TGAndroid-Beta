package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class v76 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final long d;
    public final Object e;

    public v76(int i, long j, zmc zmcVar, boolean z) {
        this.b = z;
        this.c = i;
        this.d = j;
        this.e = zmcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                bm.f3(new hq3((LaunchActivity) obj, tLObject, this.c, this.d, this.b));
                return;
            default:
                bm.f3(new hq3(tL_error, this.b, this.c, this.d, (zmc) obj));
                return;
        }
    }

    public v76(LaunchActivity launchActivity, int i, long j, boolean z) {
        this.e = launchActivity;
        this.c = i;
        this.d = j;
        this.b = z;
    }
}
