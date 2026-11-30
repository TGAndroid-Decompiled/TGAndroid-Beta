package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h92 implements fd, ph7, ze6, mh7 {
    public final byte a;
    public final n92 b;

    public h92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override
    public final void A(boolean z) {
        boolean P1 = hl.P1();
        int i = lq7.s;
        n92 n92Var = this.b;
        if (P1) {
            n92Var.getNotificationCenter().k(i, Long.valueOf(-n92Var.w0));
        } else {
            n92Var.getNotificationCenter().k(i, new Object[0]);
        }
        n92Var.finishFragment();
        n92Var.getNotificationCenter().k(lq7.J2, Long.valueOf(-n92Var.x0.id), null, n92Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        n92 n92Var = this.b;
        TLRPC.ChatFull chatFull = n92Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        n92Var.t0(false, true);
        n92Var.getMessagesController().e3(0, n92Var.w0, true);
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 4:
                n92Var.x0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    n92Var.O0 = false;
                    return;
                }
                n92Var.w0 = j;
                n92Var.x0 = n92Var.getMessagesController().M0(Long.valueOf(j));
                n92Var.O0 = false;
                TLRPC.ChatFull chatFull = n92Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                n92Var.n0();
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.n0();
                return;
            case 1:
                n92Var.finishFragment();
                return;
            case 2:
                n92Var.n0();
                return;
            default:
                n92Var.finishFragment();
                return;
        }
    }
}
