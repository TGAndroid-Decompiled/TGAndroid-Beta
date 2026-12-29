package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class c86 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;

    public c86(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (tLObject != null) {
                    nm.h3(new m66(launchActivity, (j6d) tLObject, (byte) 6));
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.I1;
                nm.h3(new m66(launchActivity, tLObject, (byte) 1));
                return;
        }
    }
}
