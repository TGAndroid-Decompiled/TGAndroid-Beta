package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bc2 implements wd, mr7, ro6, jr7 {
    public final byte a;
    public final ic2 b;

    public bc2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ic2 ic2Var = this.b;
        TLRPC.ChatFull chatFull = ic2Var.B0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ic2Var.C0(false, true);
        ic2Var.getMessagesController().e3(0, ic2Var.z0, true);
    }

    @Override
    public final void m(boolean z) {
        boolean R1 = cm.R1();
        int i = v18.s;
        ic2 ic2Var = this.b;
        if (R1) {
            ic2Var.getNotificationCenter().k(i, Long.valueOf(-ic2Var.z0));
        } else {
            ic2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ic2Var.finishFragment();
        ic2Var.getNotificationCenter().k(v18.L2, Long.valueOf(-ic2Var.A0.id), null, ic2Var.A0, Boolean.valueOf(z));
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                ic2Var.v0();
                return;
            case 1:
                ic2Var.finishFragment();
                return;
            case 2:
                ic2Var.v0();
                return;
            default:
                ic2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 4:
                ic2Var.G0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    ic2Var.R0 = false;
                    return;
                }
                ic2Var.z0 = j;
                ic2Var.A0 = ic2Var.getMessagesController().M0(Long.valueOf(j));
                ic2Var.R0 = false;
                TLRPC.ChatFull chatFull = ic2Var.B0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                ic2Var.v0();
                return;
        }
    }
}
