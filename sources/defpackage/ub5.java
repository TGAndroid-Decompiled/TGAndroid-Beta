package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ub5 implements nbf {
    public final byte a = 0;
    public final uc5 b;
    public final lvc c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ub5(uc5 uc5Var, kg2 kg2Var, lvc lvcVar, String str, byte[] bArr, JSONArray jSONArray, j2d j2dVar) {
        this.b = uc5Var;
        this.f = kg2Var;
        this.c = lvcVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = j2dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                ca5 ca5Var = (ca5) this.f;
                pa5 pa5Var = (pa5) this.g;
                lvc lvcVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                qc5 qc5Var = (qc5) this.h;
                cmd cmdVar = (cmd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc5Var.getClass();
                if (tL_error == null && cmdVar != null) {
                    Utilities.e.b(new lp0(uc5Var, pa5Var, lvcVar, str, bArr, qc5Var, cmdVar, ca5Var, (byte) 4));
                    return;
                } else {
                    ca5Var.a(uc5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                kg2 kg2Var = (kg2) this.f;
                lvc lvcVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                j2d j2dVar = (j2d) this.h;
                pa5 pa5Var2 = (pa5) obj;
                String str3 = (String) obj2;
                uc5Var.getClass();
                if (str3 == null && pa5Var2 != null) {
                    pa5 b2 = pa5Var2.b();
                    Utilities.e.b(new lp0(uc5Var, b2, lvcVar2, str2, bArr2, jSONArray, j2dVar, new kg2(b2, kg2Var, (byte) 24), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                kg2Var.a(null, str3);
                return;
        }
    }

    public ub5(uc5 uc5Var, ca5 ca5Var, pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, qc5 qc5Var) {
        this.b = uc5Var;
        this.f = ca5Var;
        this.g = pa5Var;
        this.c = lvcVar;
        this.d = str;
        this.e = bArr;
        this.h = qc5Var;
    }
}
