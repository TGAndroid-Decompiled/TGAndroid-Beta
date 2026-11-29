package defpackage;

import org.telegram.tgnet.TLRPC;
public final class da2 implements fe, ih7, pe6, fh7 {
    public final byte a;
    public final ja2 b;

    public da2(ja2 ja2Var, byte b) {
        this.a = b;
        this.b = ja2Var;
    }

    @Override
    public final void A(boolean z) {
        boolean O1 = hm.O1();
        int i = op7.s;
        ja2 ja2Var = this.b;
        if (O1) {
            ja2Var.getNotificationCenter().k(i, Long.valueOf(-ja2Var.w0));
        } else {
            ja2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ja2Var.finishFragment();
        ja2Var.getNotificationCenter().k(op7.J2, Long.valueOf(-ja2Var.x0.id), null, ja2Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ja2 ja2Var = this.b;
        TLRPC.ChatFull chatFull = ja2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ja2Var.u0(false, true);
        ja2Var.getMessagesController().f3(0, ja2Var.w0, true);
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 4:
                ja2Var.y0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    ja2Var.O0 = false;
                    return;
                }
                ja2Var.w0 = j;
                ja2Var.x0 = ja2Var.getMessagesController().N0(Long.valueOf(j));
                ja2Var.O0 = false;
                TLRPC.ChatFull chatFull = ja2Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                ja2Var.o0();
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 0:
                ja2Var.o0();
                return;
            case 1:
                ja2Var.finishFragment();
                return;
            case 2:
                ja2Var.o0();
                return;
            default:
                ja2Var.finishFragment();
                return;
        }
    }
}
