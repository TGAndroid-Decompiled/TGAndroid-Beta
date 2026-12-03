package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class fv8 implements Runnable {
    public final byte a;
    public final TLRPC.User b;

    public fv8(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.Z6;
                ol.g("@" + lhc.p(user));
                return;
            case 1:
                fr8.b1(new ArrayList(Arrays.asList(user)));
                return;
            case 2:
                fr8.b1(new ArrayList(Arrays.asList(user)));
                return;
            default:
                fr8.b1(new ArrayList(Arrays.asList(user)));
                return;
        }
    }
}
