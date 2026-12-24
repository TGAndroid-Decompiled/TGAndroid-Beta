package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
public final class de6 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;

    public de6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                if (tLObject != null) {
                    cn.g3(new pc6(launchActivity, (TL_account.Password) tLObject, (byte) 5));
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.J1;
                cn.g3(new pc6(launchActivity, tLObject, (byte) 10));
                return;
        }
    }
}
