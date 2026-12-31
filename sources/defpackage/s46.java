package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class s46 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;

    public s46(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (tLObject != null) {
                    pm.h3(new b36(launchActivity, (led) tLObject, (byte) 5));
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.I1;
                pm.h3(new b36(launchActivity, tLObject, (byte) 2));
                return;
        }
    }
}
