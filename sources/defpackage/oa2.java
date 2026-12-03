package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oa2 implements md, ij7, qg6, fj7 {
    public final byte a;
    public final ua2 b;

    public oa2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ua2 ua2Var = this.b;
        TLRPC.ChatFull chatFull = ua2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ua2Var.u0(false, true);
        ua2Var.getMessagesController().d3(0, ua2Var.w0, true);
    }

    @Override
    public final void i(boolean z) {
        boolean P1 = ol.P1();
        int i = ds7.s;
        ua2 ua2Var = this.b;
        if (P1) {
            ua2Var.getNotificationCenter().k(i, Long.valueOf(-ua2Var.w0));
        } else {
            ua2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ua2Var.finishFragment();
        ua2Var.getNotificationCenter().k(ds7.J2, Long.valueOf(-ua2Var.x0.id), null, ua2Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                ua2Var.o0();
                return;
            case 1:
                ua2Var.finishFragment();
                return;
            case 2:
                ua2Var.o0();
                return;
            default:
                ua2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 4:
                ua2Var.y0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    ua2Var.O0 = false;
                    return;
                }
                ua2Var.w0 = j;
                ua2Var.x0 = ua2Var.getMessagesController().M0(Long.valueOf(j));
                ua2Var.O0 = false;
                TLRPC.ChatFull chatFull = ua2Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                ua2Var.o0();
                return;
        }
    }
}
