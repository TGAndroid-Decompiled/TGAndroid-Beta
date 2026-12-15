package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class oy8 implements Runnable {
    public final byte a;
    public final TLRPC.User b;

    public oy8(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                bm.g("@" + klc.p(user));
                return;
            case 1:
                su8.b1(new ArrayList(Arrays.asList(user)));
                return;
            case 2:
                su8.b1(new ArrayList(Arrays.asList(user)));
                return;
            default:
                su8.b1(new ArrayList(Arrays.asList(user)));
                return;
        }
    }
}
