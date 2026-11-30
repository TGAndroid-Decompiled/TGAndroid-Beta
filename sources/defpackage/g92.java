package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g92 implements ed, mg7, ud6, jg7 {
    public final byte a;
    public final m92 b;

    public g92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override
    public final void A(boolean z) {
        boolean P1 = gl.P1();
        int i = ep7.s;
        m92 m92Var = this.b;
        if (P1) {
            m92Var.getNotificationCenter().k(i, Long.valueOf(-m92Var.w0));
        } else {
            m92Var.getNotificationCenter().k(i, new Object[0]);
        }
        m92Var.finishFragment();
        m92Var.getNotificationCenter().k(ep7.K2, Long.valueOf(-m92Var.x0.id), null, m92Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        m92 m92Var = this.b;
        TLRPC.ChatFull chatFull = m92Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        m92Var.s0(false, true);
        m92Var.getMessagesController().e3(0, m92Var.w0, true);
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 4:
                m92Var.x0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    m92Var.O0 = false;
                    return;
                }
                m92Var.w0 = j;
                m92Var.x0 = m92Var.getMessagesController().M0(Long.valueOf(j));
                m92Var.O0 = false;
                TLRPC.ChatFull chatFull = m92Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                m92Var.m0();
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.m0();
                return;
            case 1:
                m92Var.finishFragment();
                return;
            case 2:
                m92Var.m0();
                return;
            default:
                m92Var.finishFragment();
                return;
        }
    }
}
