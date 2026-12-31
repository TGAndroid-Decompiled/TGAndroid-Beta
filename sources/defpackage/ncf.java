package defpackage;

import java.util.HashMap;
public final class ncf {
    public final qc0 a;
    public final String b;
    public final y44 c;
    public final q9f d;
    public final ocf e;

    public ncf(qc0 qc0Var, String str, y44 y44Var, q9f q9fVar, ocf ocfVar) {
        this.a = qc0Var;
        this.b = str;
        this.c = y44Var;
        this.d = q9fVar;
        this.e = ocfVar;
    }

    public final void a(mb0 mb0Var, pcf pcfVar) {
        q9f q9fVar = this.d;
        if (q9fVar != null) {
            ocf ocfVar = this.e;
            td3 td3Var = ocfVar.c;
            qc0 b = this.a.b(mb0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(ocfVar.a.a());
            obj.g = Long.valueOf(ocfVar.b.a());
            obj.a = this.b;
            obj.e = new r44(this.c, (byte[]) q9fVar.apply(mb0Var.b));
            obj.c = mb0Var.a;
            gc0 gc0Var = mb0Var.d;
            if (gc0Var != null) {
                obj.d = gc0Var.a;
            }
            td3Var.b.execute(new wo1(td3Var, b, pcfVar, obj.b(), (byte) 12));
            return;
        }
        scg.i("Null transformer");
    }
}
