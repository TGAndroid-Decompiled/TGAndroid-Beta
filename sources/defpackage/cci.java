package defpackage;

import android.content.Context;
public final class cci implements xai {
    public final w56 a;
    public final q9i b;

    public cci(Context context, q9i q9iVar) {
        this.b = q9iVar;
        y61 y61Var = y61.e;
        ocf.b(context);
        mcf c = ocf.a().c(y61Var);
        if (y61.d.contains(new y44("json"))) {
            new w56(new sbi(c, (byte) 0));
        }
        this.a = new w56(new sbi(c, (byte) 1));
    }

    @Override
    public final void a(yy yyVar) {
        mb0 mb0Var;
        this.b.getClass();
        ncf ncfVar = (ncf) this.a.get();
        if (yyVar.b) {
            mb0Var = mb0.a(yyVar.l());
        } else {
            mb0Var = new mb0(null, yyVar.l(), xr8.b, null);
        }
        ncfVar.a(mb0Var, new v8f((byte) 8));
    }
}
