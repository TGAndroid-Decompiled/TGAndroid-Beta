package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
import org.telegram.ui.Wallet.c;
public final class cj2 implements vwc {
    public final byte a;
    public final Object b;
    public final Object c;

    public cj2(c cVar, String str, cxc cxcVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = cxcVar;
    }

    private final void b(Object obj, Object obj2) {
        ij6 ij6Var = (ij6) this.b;
        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.c;
        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        ij6Var.c();
        if (tL_error != null) {
            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                ij6.d().I(2131624012, uo6.M0(2131753083, null), uo6.M0(2131753084, null)).j();
                return;
            } else {
                ij6.d().g0(tL_error, false);
                return;
            }
        }
        f68.b(ij6Var.d, ij6Var.b, tLMethod_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        yk8 yk8Var = (yk8) this.b;
        TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = (TLMethod_phone_getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        em6 em6Var = yk8Var.c0;
        int i = yk8Var.R;
        boolean z2 = false;
        yk8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = yk8Var.S;
        if (inputGroupCall != null && inputGroupCall.id == tLMethod_phone_getGroupCallStars.call.id) {
            if (groupcallstars != null) {
                cq7.w1(i).p4(groupcallstars.users, false);
                cq7.w1(i).i4(groupcallstars.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= groupcallstars.top_donors.size()) {
                        break;
                    } else if (groupcallstars.top_donors.get(i2).my) {
                        if (groupcallstars.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = groupcallstars.total_stars;
                if (j != yk8Var.U || yk8Var.W != z) {
                    z2 = true;
                }
                yk8Var.U = j;
                yk8Var.a0 = groupcallstars.top_donors;
                yk8Var.W = z;
                if (z2) {
                    yk8Var.i();
                }
                yk8Var.s();
            }
            if (yk8Var.isAttachedToWindow()) {
                cn.r(em6Var);
                cn.h3(em6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r25, java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj2.a(java.lang.Object, java.lang.Object):void");
    }

    public cj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
