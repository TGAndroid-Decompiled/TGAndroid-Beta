package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class jx1 implements xmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jx1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                byc bycVar = (byc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.U7;
                vw1 vw1Var = chatActivityEnterView.o6;
                boolean z = false;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    bycVar.run();
                    long K2 = chatActivityEnterView.K2(str, new kp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.n6 = z;
                    bm.r(vw1Var);
                    bm.g3(vw1Var, K2 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                cnc cncVar = (cnc) obj6;
                byte[] bArr = (byte[]) obj5;
                b95 b95Var = (b95) obj4;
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
                        cncVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.D0(walletState);
                new s95(i2, c.C(), cVar.y()).q(ilc.h(i2).e(), bArr, b95Var, cncVar);
                cVar.c0();
                return;
            default:
                f5d f5dVar = (f5d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                cnc cncVar2 = (cnc) obj3;
                if (!c.b(f5dVar.f, cVar2.y())) {
                    cncVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.r0(user, str3, 0L, str4, null, f5dVar.e, null, new wo9(f5dVar, cncVar2, (byte) 27), null);
                    return;
                }
        }
    }
}
