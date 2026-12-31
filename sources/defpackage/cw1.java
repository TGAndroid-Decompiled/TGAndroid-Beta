package defpackage;

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class cw1 implements tjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cw1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                mwf mwfVar = (mwf) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                float f = ChatActivityEnterView.s9;
                jv1 jv1Var = chatActivityEnterView.r6;
                boolean z = false;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.Q0 = System.currentTimeMillis();
                    mwfVar.run();
                    long r3 = chatActivityEnterView.r3(str, new wo1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    if (num.intValue() == 0) {
                        z = true;
                    }
                    chatActivityEnterView.q6 = z;
                    pm.r(jv1Var);
                    pm.i3(jv1Var, r3 + 500);
                    return;
                }
                return;
            case 1:
                c cVar = (c) obj7;
                yjf yjfVar = (yjf) obj6;
                byte[] bArr = (byte[]) obj5;
                v75 v75Var = (v75) obj4;
                acd acdVar = (acd) obj;
                jxb jxbVar = (jxb) obj2;
                r0c r0cVar = (r0c) obj3;
                int i = cVar.a;
                if (jxbVar != null) {
                    if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                        String str2 = jxbVar.text;
                        if (str2 == null) {
                            str2 = "NULL_ERROR";
                        }
                        yjfVar.a(str2);
                        return;
                    }
                    return;
                }
                cVar.G0(acdVar);
                new l85(i, c.E(), cVar.A()).q(zhf.h(i).e(), bArr, v75Var, yjfVar);
                cVar.f0();
                return;
            default:
                m3g m3gVar = (m3g) obj7;
                c cVar2 = (c) obj6;
                s8d s8dVar = (s8d) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                yjf yjfVar2 = (yjf) obj3;
                if (!c.b(m3gVar.f, cVar2.A())) {
                    yjfVar2.a("WALLET_CHANGED");
                    return;
                } else {
                    cVar2.u0(s8dVar, str3, 0L, str4, null, m3gVar.e, null, new b2g(m3gVar, yjfVar2, (byte) 2), null);
                    return;
                }
        }
    }
}
