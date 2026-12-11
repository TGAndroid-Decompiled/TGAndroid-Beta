package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class vp1 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;

    public vp1(int i, int i2, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.c = z;
        this.d = i2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj;
                li7 messagesController = hw1Var.getMessagesController();
                long j2 = hw1Var.l6;
                if (ve2.T(hw1Var.e)) {
                    j = hw1Var.l6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, this.b, this.d, this.c, new po1(hw1Var, (byte) 24));
                return;
            default:
                final String str = (String) obj;
                TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
                getuniquestargift.slug = str;
                final int i = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                final int i2 = this.d;
                final boolean z = this.c;
                connectionsManager.sendRequest(getuniquestargift, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        am.f3(new n31(tLObject, i, z, i2, str));
                    }
                });
                return;
        }
    }

    public vp1(hw1 hw1Var, int i, int i2, boolean z) {
        this.e = hw1Var;
        this.b = i;
        this.d = i2;
        this.c = z;
    }
}
