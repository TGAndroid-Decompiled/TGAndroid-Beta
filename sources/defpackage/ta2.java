package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ta2 implements re, wm7, tm7, hk6 {
    public final byte a;
    public final bb2 b;

    public ta2(bb2 bb2Var, byte b) {
        this.a = b;
        this.b = bb2Var;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ?? tLObject = new TLObject();
        tLObject.address = messageMedia.address;
        tLObject.geo_point = messageMedia.geo;
        bb2 bb2Var = this.b;
        dxb dxbVar = bb2Var.C0;
        dxbVar.location = tLObject;
        dxbVar.flags |= 32768;
        bb2Var.C0(false, true);
        bb2Var.getMessagesController().h3(0, bb2Var.A0, true);
    }

    @Override
    public final void n(boolean z) {
        boolean S1 = nm.S1();
        int i = ex7.s;
        bb2 bb2Var = this.b;
        if (S1) {
            bb2Var.getNotificationCenter().k(i, Long.valueOf(-bb2Var.A0));
        } else {
            bb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        bb2Var.finishFragment();
        bb2Var.getNotificationCenter().k(ex7.L2, Long.valueOf(-bb2Var.B0.id), null, bb2Var.B0, Boolean.valueOf(z));
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 4:
                bb2Var.G0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    bb2Var.S0 = false;
                    return;
                }
                bb2Var.A0 = j;
                bb2Var.B0 = bb2Var.getMessagesController().O0(Long.valueOf(j));
                bb2Var.S0 = false;
                dxb dxbVar = bb2Var.C0;
                if (dxbVar != null) {
                    dxbVar.hidden_prehistory = true;
                }
                bb2Var.w0();
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 0:
                bb2Var.w0();
                return;
            case 1:
                bb2Var.finishFragment();
                return;
            case 2:
                bb2Var.w0();
                return;
            default:
                bb2Var.finishFragment();
                return;
        }
    }
}
