package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class sb5 implements w7f {
    public final byte a = 0;
    public final sc5 b;
    public final ssc c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public sb5(sc5 sc5Var, jg2 jg2Var, ssc sscVar, String str, byte[] bArr, JSONArray jSONArray, pzc pzcVar) {
        this.b = sc5Var;
        this.f = jg2Var;
        this.c = sscVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = pzcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        sc5 sc5Var = this.b;
        switch (b) {
            case 0:
                aa5 aa5Var = (aa5) this.f;
                oa5 oa5Var = (oa5) this.g;
                ssc sscVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                oc5 oc5Var = (oc5) this.h;
                ijd ijdVar = (ijd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sc5Var.getClass();
                if (tL_error == null && ijdVar != null) {
                    Utilities.e.b(new lp0(sc5Var, oa5Var, sscVar, str, bArr, oc5Var, ijdVar, aa5Var, (byte) 4));
                    return;
                } else {
                    aa5Var.a(sc5.z(tL_error, "registerKey"));
                    return;
                }
            default:
                jg2 jg2Var = (jg2) this.f;
                ssc sscVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                pzc pzcVar = (pzc) this.h;
                oa5 oa5Var2 = (oa5) obj;
                String str3 = (String) obj2;
                sc5Var.getClass();
                if (str3 == null && oa5Var2 != null) {
                    oa5 b2 = oa5Var2.b();
                    Utilities.e.b(new lp0(sc5Var, b2, sscVar2, str2, bArr2, jSONArray, pzcVar, new jg2(b2, jg2Var, (byte) 24), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                jg2Var.a(null, str3);
                return;
        }
    }

    public sb5(sc5 sc5Var, aa5 aa5Var, oa5 oa5Var, ssc sscVar, String str, byte[] bArr, oc5 oc5Var) {
        this.b = sc5Var;
        this.f = aa5Var;
        this.g = oa5Var;
        this.c = sscVar;
        this.d = str;
        this.e = bArr;
        this.h = oc5Var;
    }
}
