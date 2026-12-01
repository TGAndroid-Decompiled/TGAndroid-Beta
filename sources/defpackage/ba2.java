package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ba2 implements ed, pi7, wf6, mi7 {
    public final byte a;
    public final ha2 b;

    public ba2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ha2 ha2Var = this.b;
        TLRPC.ChatFull chatFull = ha2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ha2Var.t0(false, true);
        ha2Var.getMessagesController().e3(0, ha2Var.w0, true);
    }

    @Override
    public final void i(boolean z) {
        boolean P1 = gl.P1();
        int i = kr7.s;
        ha2 ha2Var = this.b;
        if (P1) {
            ha2Var.getNotificationCenter().k(i, Long.valueOf(-ha2Var.w0));
        } else {
            ha2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ha2Var.finishFragment();
        ha2Var.getNotificationCenter().k(kr7.J2, Long.valueOf(-ha2Var.x0.id), null, ha2Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.n0();
                return;
            case 1:
                ha2Var.finishFragment();
                return;
            case 2:
                ha2Var.n0();
                return;
            default:
                ha2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 4:
                ha2Var.x0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    ha2Var.O0 = false;
                    return;
                }
                ha2Var.w0 = j;
                ha2Var.x0 = ha2Var.getMessagesController().M0(Long.valueOf(j));
                ha2Var.O0 = false;
                TLRPC.ChatFull chatFull = ha2Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                ha2Var.n0();
                return;
        }
    }
}
