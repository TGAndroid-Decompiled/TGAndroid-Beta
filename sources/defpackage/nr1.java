package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nr1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final vh7 h;
    public final z5d n;
    public final TLRPC.Chat r;
    public final int s;
    public final vh7 w;

    public nr1(rx1 rx1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, vh7 vh7Var, z5d z5dVar, TLRPC.Chat chat, int i3, vh7 vh7Var2, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = vh7Var;
        this.n = z5dVar;
        this.r = chat;
        this.s = i3;
        this.w = vh7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                rx1Var.G6(new nr1(rx1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                rx1 rx1Var2 = this.b;
                if (this.c == rx1Var2.vd) {
                    rx1Var2.xd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        rx1Var2.Cd = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        kq7.m5(qo6.M0(2131752381, null), rx1Var2);
                        rx1Var2.yd = 0;
                        rx1Var2.zd = false;
                        rx1Var2.E0.n1();
                        return;
                    }
                    rx1Var2.ab(rx1Var2.Bd, rx1Var2.Cd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
