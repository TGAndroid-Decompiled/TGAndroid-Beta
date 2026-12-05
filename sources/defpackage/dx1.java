package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class dx1 implements akc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dx1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                evc evcVar = (evc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.Y7;
                ow1 ow1Var = chatActivityEnterView.q6;
                boolean z = false;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    evcVar.run();
                    long K2 = chatActivityEnterView.K2(str, new dp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.p6 = z;
                    pl.r(ow1Var);
                    pl.f3(ow1Var, K2 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                fkc fkcVar = (fkc) obj6;
                byte[] bArr = (byte[]) obj5;
                v65 v65Var = (v65) obj4;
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
                        fkcVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.C0(walletState);
                new m75(i2, c.C(), cVar.y()).q(nic.h(i2).e(), bArr, v65Var, fkcVar);
                cVar.c0();
                return;
            default:
                f2d f2dVar = (f2d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                fkc fkcVar2 = (fkc) obj3;
                if (!c.b(f2dVar.f, cVar2.y())) {
                    fkcVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.q0(user, str3, 0L, str4, null, f2dVar.e, null, new xx9(f2dVar, fkcVar2, (byte) 24), null);
                    return;
                }
        }
    }
}
