package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class vi2 implements jhe {
    public final byte a;
    public final Object b;
    public final Object c;

    public vi2(c cVar, String str, qhe qheVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = qheVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        tl8 tl8Var = (tl8) this.b;
        dgd dgdVar = (dgd) this.c;
        gpc gpcVar = (gpc) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        am6 am6Var = tl8Var.c0;
        int i = tl8Var.R;
        boolean z2 = false;
        tl8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = tl8Var.S;
        if (inputGroupCall != null && inputGroupCall.id == dgdVar.call.id) {
            if (gpcVar != null) {
                kq7.w1(i).q4(gpcVar.users, false);
                kq7.w1(i).j4(gpcVar.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= gpcVar.top_donors.size()) {
                        break;
                    } else if (gpcVar.top_donors.get(i2).my) {
                        if (gpcVar.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = gpcVar.total_stars;
                if (j != tl8Var.U || tl8Var.W != z) {
                    z2 = true;
                }
                tl8Var.U = j;
                tl8Var.a0 = gpcVar.top_donors;
                tl8Var.W = z;
                if (z2) {
                    tl8Var.i();
                }
                tl8Var.s();
            }
            if (tl8Var.isAttachedToWindow()) {
                an.r(am6Var);
                an.i3(am6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi2.a(java.lang.Object, java.lang.Object):void");
    }

    public vi2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
