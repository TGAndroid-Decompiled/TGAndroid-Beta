package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
public final class q66 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;

    public q66(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (tLObject != null) {
                    am.f3(new ti5(launchActivity, (TL_account.Password) tLObject, (byte) 26));
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.D1;
                am.f3(new ti5(launchActivity, tLObject, (byte) 24));
                return;
        }
    }
}
