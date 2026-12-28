package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class jg2 implements w7f {
    public final byte a;
    public final Object b;
    public final Object c;

    public jg2(c cVar, String str, d8f d8fVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = d8fVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        qd8 qd8Var = (qd8) this.b;
        b8e b8eVar = (b8e) this.c;
        pgd pgdVar = (pgd) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        vf6 vf6Var = qd8Var.c0;
        int i = qd8Var.R;
        boolean z2 = false;
        qd8Var.b0 = false;
        h4c h4cVar = qd8Var.S;
        if (h4cVar != null && h4cVar.id == b8eVar.call.id) {
            if (pgdVar != null) {
                gj7.w1(i).q4(pgdVar.users, false);
                gj7.w1(i).j4(pgdVar.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= pgdVar.top_donors.size()) {
                        break;
                    } else if (pgdVar.top_donors.get(i2).my) {
                        if (pgdVar.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = pgdVar.total_stars;
                if (j != qd8Var.U || qd8Var.W != z) {
                    z2 = true;
                }
                qd8Var.U = j;
                qd8Var.a0 = pgdVar.top_donors;
                qd8Var.W = z;
                if (z2) {
                    qd8Var.i();
                }
                qd8Var.s();
            }
            if (qd8Var.isAttachedToWindow()) {
                nm.r(vf6Var);
                nm.i3(vf6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.a(java.lang.Object, java.lang.Object):void");
    }

    public jg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
