package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ad2 implements we, ks7, hs7, xp6 {
    public final byte a;
    public final id2 b;

    public ad2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        id2 id2Var = this.b;
        TLRPC.ChatFull chatFull = id2Var.C0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        id2Var.C0(false, true);
        id2Var.getMessagesController().j3(0, id2Var.A0, true);
    }

    @Override
    public final void p(boolean z) {
        boolean S1 = cn.S1();
        int i = v28.s;
        id2 id2Var = this.b;
        if (S1) {
            id2Var.getNotificationCenter().k(i, Long.valueOf(-id2Var.A0));
        } else {
            id2Var.getNotificationCenter().k(i, new Object[0]);
        }
        id2Var.finishFragment();
        id2Var.getNotificationCenter().k(v28.L2, Long.valueOf(-id2Var.B0.id), null, id2Var.B0, Boolean.valueOf(z));
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 4:
                id2Var.G0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    id2Var.S0 = false;
                    return;
                }
                id2Var.A0 = j;
                id2Var.B0 = id2Var.getMessagesController().O0(Long.valueOf(j));
                id2Var.S0 = false;
                TLRPC.ChatFull chatFull = id2Var.C0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                id2Var.w0();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                id2Var.w0();
                return;
            case 1:
                id2Var.finishFragment();
                return;
            case 2:
                id2Var.w0();
                return;
            default:
                id2Var.finishFragment();
                return;
        }
    }
}
