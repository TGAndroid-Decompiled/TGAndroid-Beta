package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.Wallet.c;
public final class g75 implements rjf {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public g75(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                v75 v75Var = (v75) this.d;
                rjf rjfVar = (rjf) this.e;
                boolean z = this.b;
                yud yudVar = (yud) obj;
                jxb jxbVar = (jxb) obj2;
                if (yudVar == null) {
                    v75Var.close();
                    if (jxbVar == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = jxbVar.text;
                    }
                    rjfVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                os2.w(sb, yudVar.expires, ", now = ", currentTime, ", expires in ");
                sb.append(yudVar.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new j75(cVar, z, v75Var, yudVar, currentTime, rjfVar));
                return;
            default:
                aa5 aa5Var = (aa5) this.c;
                se7 se7Var = (se7) this.d;
                x95 x95Var = (x95) this.e;
                boolean z2 = this.b;
                v75 v75Var2 = (v75) obj;
                String str2 = (String) obj2;
                if (v75Var2 != null && str2 == null) {
                    v75 b = v75Var2.b();
                    i75 i75Var = new i75(b, se7Var, (byte) 7);
                    String str3 = x95Var.e;
                    u1d u1dVar = x95Var.a;
                    if ("sendTransaction".equals(str3) && gg7.w1(aa5Var.a).d4.contains(aa5.k(u1dVar.id, x95Var.b).concat(".transfer"))) {
                        aa5Var.B(x95Var, b, i75Var);
                        return;
                    }
                    s95 s95Var = new s95(aa5Var, x95Var, i75Var, z2, b);
                    if (u1dVar.closed) {
                        s95Var.a(null);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = u1dVar.id;
                    tLMethod.client_id = u1dVar.client_id;
                    aa5Var.f.sendRequestTyped(tLMethod, new mc((byte) 0), new tv0(i75Var, b, x95Var, s95Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                se7Var.a(str2);
                return;
        }
    }
}
