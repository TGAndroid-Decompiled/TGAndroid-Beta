package defpackage;

import android.content.Context;
public final class a6g implements p5g {
    public final kf6 a;
    public final j5g b;

    public a6g(Context context, j5g j5gVar) {
        this.b = j5gVar;
        r81 r81Var = r81.e;
        fpc.b(context);
        dpc c = fpc.a().c(r81Var);
        if (r81.d.contains(new pa4("json"))) {
            new kf6(new opf(c, (byte) 6));
        }
        this.a = new kf6(new opf(c, (byte) 7));
    }

    @Override
    public final void a(tz tzVar) {
        jc0 jc0Var;
        this.b.getClass();
        epc epcVar = (epc) this.a.get();
        if (tzVar.b) {
            jc0Var = jc0.a(tzVar.l());
        } else {
            jc0Var = new jc0(null, tzVar.l(), v29.b, null);
        }
        epcVar.a(jc0Var, new qac((byte) 10));
    }
}
