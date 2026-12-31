package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ob5 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public ob5(rf6 rf6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = rf6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                pm.h3(new vs1((rd5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                rf6 rf6Var = (rf6) obj;
                if (tLObject instanceof Vector) {
                    pm.h3(new vs1(rf6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, jxbVar);
                return;
        }
    }

    public ob5(ss7 ss7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ss7Var;
        this.c = i;
        this.b = z;
    }
}
