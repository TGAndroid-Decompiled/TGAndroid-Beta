package defpackage;

import android.content.Context;
public final class rki implements gki {
    public final h96 a;
    public final aki b;

    public rki(Context context, aki akiVar) {
        this.b = akiVar;
        k71 k71Var = k71.e;
        h4f.b(context);
        f4f c = h4f.a().c(k71Var);
        if (k71.d.contains(new w64("json"))) {
            new h96(new e4i(c, (byte) 6));
        }
        this.a = new h96(new e4i(c, (byte) 7));
    }

    @Override
    public final void a(cz czVar) {
        rb0 rb0Var;
        this.b.getClass();
        g4f g4fVar = (g4f) this.a.get();
        if (czVar.b) {
            rb0Var = rb0.a(czVar.k());
        } else {
            rb0Var = new rb0(null, czVar.k(), ww8.b, null);
        }
        g4fVar.a(rb0Var, new cze((byte) 10));
    }
}
