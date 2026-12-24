package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class c79 implements Runnable {
    public final byte a;
    public final TLRPC.User b;

    public c79(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                cn.g("@" + uwc.p(user));
                return;
            case 1:
                d39.c1(new ArrayList(Arrays.asList(user)));
                return;
            case 2:
                d39.c1(new ArrayList(Arrays.asList(user)));
                return;
            default:
                d39.c1(new ArrayList(Arrays.asList(user)));
                return;
        }
    }
}
