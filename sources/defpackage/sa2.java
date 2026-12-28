package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sa2 implements re, rl7, ol7, mj6 {
    public final byte a;
    public final ab2 b;

    public sa2(ab2 ab2Var, byte b) {
        this.a = b;
        this.b = ab2Var;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ?? tLObject = new TLObject();
        tLObject.address = messageMedia.address;
        tLObject.geo_point = messageMedia.geo;
        ab2 ab2Var = this.b;
        vub vubVar = ab2Var.C0;
        vubVar.location = tLObject;
        vubVar.flags |= 32768;
        ab2Var.C0(false, true);
        ab2Var.getMessagesController().j3(0, ab2Var.A0, true);
    }

    @Override
    public final void n(boolean z) {
        boolean S1 = nm.S1();
        int i = yv7.s;
        ab2 ab2Var = this.b;
        if (S1) {
            ab2Var.getNotificationCenter().k(i, Long.valueOf(-ab2Var.A0));
        } else {
            ab2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ab2Var.finishFragment();
        ab2Var.getNotificationCenter().k(yv7.L2, Long.valueOf(-ab2Var.B0.id), null, ab2Var.B0, Boolean.valueOf(z));
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 4:
                ab2Var.G0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    ab2Var.S0 = false;
                    return;
                }
                ab2Var.A0 = j;
                ab2Var.B0 = ab2Var.getMessagesController().O0(Long.valueOf(j));
                ab2Var.S0 = false;
                vub vubVar = ab2Var.C0;
                if (vubVar != null) {
                    vubVar.hidden_prehistory = true;
                }
                ab2Var.w0();
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 0:
                ab2Var.w0();
                return;
            case 1:
                ab2Var.finishFragment();
                return;
            case 2:
                ab2Var.w0();
                return;
            default:
                ab2Var.finishFragment();
                return;
        }
    }
}
