package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class ex1 implements pbf {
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
                jof jofVar = (jof) obj5;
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
                    jofVar.run();
                    long p3 = chatActivityEnterView.p3(str, new qp1(chatActivityEnterView, bool, num, num2, (byte) 4));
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
                ubf ubfVar = (ubf) obj6;
                byte[] bArr = (byte[]) obj5;
                pa5 pa5Var = (pa5) obj4;
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                n5c n5cVar = (n5c) obj3;
                int i = cVar.a;
                if (tL_error != null) {
                    if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        String str2 = tL_error.text;
                        if (str2 == null) {
                            str2 = "NULL_ERROR";
                        }
                        ubfVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.G0(u4dVar);
                new fb5(i, c.E(), cVar.A()).q(t9f.h(i).e(), bArr, pa5Var, ubfVar);
                cVar.f0();
                return;
            default:
                pvf pvfVar = (pvf) obj7;
                c cVar2 = (c) obj6;
                k2d k2dVar = (k2d) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                ubf ubfVar2 = (ubf) obj3;
                if (!c.b(pvfVar.f, cVar2.A())) {
                    ubfVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.u0(k2dVar, str3, 0L, str4, null, pvfVar.e, null, new duf(pvfVar, ubfVar2, (byte) 2), null);
                    return;
                }
        }
    }
}
