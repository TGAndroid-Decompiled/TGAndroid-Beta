package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class dx1 implements kic {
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
                otc otcVar = (otc) obj5;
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
                    otcVar.run();
                    long M2 = chatActivityEnterView.M2(str, new cp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.p6 = z;
                    ol.r(ow1Var);
                    ol.e3(ow1Var, M2 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                pic picVar = (pic) obj6;
                byte[] bArr = (byte[]) obj5;
                l65 l65Var = (l65) obj4;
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
                        picVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.C0(walletState);
                new c75(i2, c.C(), cVar.y()).q(xgc.h(i2).e(), bArr, l65Var, picVar);
                cVar.c0();
                return;
            default:
                r0d r0dVar = (r0d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                pic picVar2 = (pic) obj3;
                if (!c.b(r0dVar.f, cVar2.y())) {
                    picVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.q0(user, str3, 0L, str4, null, r0dVar.e, null, new ow9(r0dVar, picVar2, (byte) 24), null);
                    return;
                }
        }
    }
}
