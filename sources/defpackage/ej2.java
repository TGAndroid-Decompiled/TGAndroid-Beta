package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
import org.telegram.ui.Wallet.c;
public final class ej2 implements dyc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ej2(c cVar, String str, kyc kycVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = kycVar;
    }

    private final void b(Object obj, Object obj2) {
        kj6 kj6Var = (kj6) this.b;
        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.c;
        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        kj6Var.c();
        if (tL_error != null) {
            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                kj6.d().I(2131624012, xo6.M0(2131753083, null), xo6.M0(2131753084, null)).j();
                return;
            } else {
                kj6.d().g0(tL_error, false);
                return;
            }
        }
        t68.b(kj6Var.d, kj6Var.b, tLMethod_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        yl8 yl8Var = (yl8) this.b;
        TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = (TLMethod_phone_getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        hm6 hm6Var = yl8Var.c0;
        int i = yl8Var.R;
        boolean z2 = false;
        yl8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = yl8Var.S;
        if (inputGroupCall != null && inputGroupCall.id == tLMethod_phone_getGroupCallStars.call.id) {
            if (groupcallstars != null) {
                pq7.v1(i).o4(groupcallstars.users, false);
                pq7.v1(i).h4(groupcallstars.chats, false);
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
                if (j != yl8Var.U || yl8Var.W != z) {
                    z2 = true;
                }
                yl8Var.U = j;
                yl8Var.a0 = groupcallstars.top_donors;
                yl8Var.W = z;
                if (z2) {
                    yl8Var.i();
                }
                yl8Var.s();
            }
            if (yl8Var.isAttachedToWindow()) {
                cn.r(hm6Var);
                cn.h3(hm6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r26, java.lang.Object r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.a(java.lang.Object, java.lang.Object):void");
    }

    public ej2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
