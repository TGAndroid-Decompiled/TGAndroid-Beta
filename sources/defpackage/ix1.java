package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class ix1 implements lmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ix1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj7;
                boolean[] zArr = (boolean[]) obj6;
                oxc oxcVar = (oxc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.U7;
                uw1 uw1Var = chatActivityEnterView.o6;
                boolean z = false;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    oxcVar.run();
                    long K2 = chatActivityEnterView.K2(str, new kp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.n6 = z;
                    bm.r(uw1Var);
                    bm.g3(uw1Var, K2 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                qmc qmcVar = (qmc) obj6;
                byte[] bArr = (byte[]) obj5;
                w85 w85Var = (w85) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                int i2 = cVar.a;
                if (tL_error != null) {
                    if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        String str2 = tL_error.text;
                        if (str2 == null) {
                            str2 = "NULL_ERROR";
                        }
                        qmcVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.D0(walletState);
                new n95(i2, c.C(), cVar.y()).q(wkc.h(i2).e(), bArr, w85Var, qmcVar);
                cVar.c0();
                return;
            default:
                r4d r4dVar = (r4d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                qmc qmcVar2 = (qmc) obj3;
                if (!c.b(r4dVar.f, cVar2.y())) {
                    qmcVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.r0(user, str3, 0L, str4, null, r4dVar.e, null, new qo9(r4dVar, qmcVar2, (byte) 27), null);
                    return;
                }
        }
    }
}
