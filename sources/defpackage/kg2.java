package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class kg2 implements nbf {
    public final byte a;
    public final Object b;
    public final Object c;

    public kg2(c cVar, String str, ubf ubfVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = ubfVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        if8 if8Var = (if8) this.b;
        yae yaeVar = (yae) this.c;
        jjd jjdVar = (jjd) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        zf6 zf6Var = if8Var.c0;
        int i = if8Var.R;
        boolean z2 = false;
        if8Var.b0 = false;
        y6c y6cVar = if8Var.S;
        if (y6cVar != null && y6cVar.id == yaeVar.call.id) {
            if (jjdVar != null) {
                mk7.w1(i).o4(jjdVar.users, false);
                mk7.w1(i).h4(jjdVar.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= jjdVar.top_donors.size()) {
                        break;
                    } else if (jjdVar.top_donors.get(i2).my) {
                        if (jjdVar.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = jjdVar.total_stars;
                if (j != if8Var.U || if8Var.W != z) {
                    z2 = true;
                }
                if8Var.U = j;
                if8Var.a0 = jjdVar.top_donors;
                if8Var.W = z;
                if (z2) {
                    if8Var.i();
                }
                if8Var.s();
            }
            if (if8Var.isAttachedToWindow()) {
                nm.r(zf6Var);
                nm.i3(zf6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r23, java.lang.Object r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.a(java.lang.Object, java.lang.Object):void");
    }

    public kg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
