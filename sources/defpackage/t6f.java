package defpackage;

import android.content.Context;
public final class t6f implements p5f {
    public final f46 a;
    public final h4f b;

    public t6f(Context context, h4f h4fVar) {
        this.b = h4fVar;
        q61 q61Var = q61.e;
        i8c.b(context);
        g8c c = i8c.a().c(q61Var);
        if (q61.d.contains(new s44("json"))) {
            new f46(new j6f(c, (byte) 0));
        }
        this.a = new f46(new j6f(c, (byte) 1));
    }

    @Override
    public final void a(ry ryVar) {
        pa0 pa0Var;
        this.b.getClass();
        h8c h8cVar = (h8c) this.a.get();
        if (ryVar.b) {
            pa0Var = pa0.a(ryVar.k());
        } else {
            pa0Var = new pa0(null, ryVar.k(), dp8.b, null);
        }
        h8cVar.a(pa0Var, new okb((byte) 19));
    }
}
