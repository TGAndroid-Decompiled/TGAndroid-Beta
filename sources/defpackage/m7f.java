package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m7f implements Runnable {
    public final byte a;
    public final n7f b;
    public final TLObject c;
    public final b81 d;
    public final TLRPC.TL_error e;

    public m7f(n7f n7fVar, TLObject tLObject, b81 b81Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = n7fVar;
        this.c = tLObject;
        this.d = b81Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        psb psbVar = psb.boolTrue;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        b81 b81Var = this.d;
        n7f n7fVar = this.b;
        switch (b) {
            case 0:
                o7f o7fVar = n7fVar.i;
                if (!mob.d(psbVar, tLObject) || tL_error != null) {
                    o7fVar.getClass();
                    z = false;
                }
                b81Var.a(Boolean.valueOf(z));
                o7fVar.getClass();
                return;
            case 1:
                o7f o7fVar2 = n7fVar.i;
                boolean z2 = tLObject instanceof y1d;
                if (z2) {
                    mk7.w1(o7fVar2.a).d4((y1d) tLObject, false);
                }
                q51.a(o7fVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                b81Var.a(Boolean.valueOf(z));
                return;
            default:
                o7f o7fVar3 = n7fVar.i;
                if (!mob.d(psbVar, tLObject) || tL_error != null) {
                    o7fVar3.getClass();
                    z = false;
                }
                b81Var.a(Boolean.valueOf(z));
                o7fVar3.getClass();
                return;
        }
    }

    public m7f(n7f n7fVar, b81 b81Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = n7fVar;
        this.d = b81Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
