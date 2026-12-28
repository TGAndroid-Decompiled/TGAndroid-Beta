package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class ex1 implements y7f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                okf okfVar = (okf) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                float f = ChatActivityEnterView.s9;
                lw1 lw1Var = chatActivityEnterView.r6;
                boolean z = false;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.Q0 = System.currentTimeMillis();
                    okfVar.run();
                    long p3 = chatActivityEnterView.p3(str, new mp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.q6 = z;
                    nm.r(lw1Var);
                    nm.i3(lw1Var, p3 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                d8f d8fVar = (d8f) obj6;
                byte[] bArr = (byte[]) obj5;
                oa5 oa5Var = (oa5) obj4;
                a2d a2dVar = (a2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                w2c w2cVar = (w2c) obj3;
                int i = cVar.a;
                if (tL_error != null) {
                    if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        String str2 = tL_error.text;
                        if (str2 == null) {
                            str2 = "NULL_ERROR";
                        }
                        d8fVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.G0(a2dVar);
                new db5(i, c.E(), cVar.A()).q(b6f.h(i).e(), bArr, oa5Var, d8fVar);
                cVar.f0();
                return;
            default:
                wrf wrfVar = (wrf) obj7;
                c cVar2 = (c) obj6;
                qzc qzcVar = (qzc) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                d8f d8fVar2 = (d8f) obj3;
                if (!c.b(wrfVar.f, cVar2.A())) {
                    d8fVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.u0(qzcVar, str3, 0L, str4, null, wrfVar.e, null, new kqf(wrfVar, d8fVar2, (byte) 2), null);
                    return;
                }
        }
    }
}
