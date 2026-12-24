package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cd2 implements we, ys7, vs7, aq6 {
    public final byte a;
    public final jd2 b;

    public cd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        jd2 jd2Var = this.b;
        TLRPC.ChatFull chatFull = jd2Var.C0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        jd2Var.C0(false, true);
        jd2Var.getMessagesController().i3(0, jd2Var.A0, true);
    }

    @Override
    public final void p(boolean z) {
        boolean S1 = cn.S1();
        int i = j38.s;
        jd2 jd2Var = this.b;
        if (S1) {
            jd2Var.getNotificationCenter().k(i, Long.valueOf(-jd2Var.A0));
        } else {
            jd2Var.getNotificationCenter().k(i, new Object[0]);
        }
        jd2Var.finishFragment();
        jd2Var.getNotificationCenter().k(j38.L2, Long.valueOf(-jd2Var.B0.id), null, jd2Var.B0, Boolean.valueOf(z));
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 4:
                jd2Var.G0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    jd2Var.S0 = false;
                    return;
                }
                jd2Var.A0 = j;
                jd2Var.B0 = jd2Var.getMessagesController().N0(Long.valueOf(j));
                jd2Var.S0 = false;
                TLRPC.ChatFull chatFull = jd2Var.C0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                jd2Var.w0();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                jd2Var.w0();
                return;
            case 1:
                jd2Var.finishFragment();
                return;
            case 2:
                jd2Var.w0();
                return;
            default:
                jd2Var.finishFragment();
                return;
        }
    }
}
