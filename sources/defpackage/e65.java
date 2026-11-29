package defpackage;
public final class e65 implements rfc {
    public final byte a = 0;
    public final c61 b;
    public final c61 c;
    public final ym7 d;
    public final wqb e;
    public final o65 f;
    public final Object g;
    public final Object h;

    public e65(c61 c61Var, c61 c61Var2, s65 s65Var, o65 o65Var, ym7 ym7Var, wqb wqbVar, wf4 wf4Var) {
        this.b = c61Var;
        this.c = c61Var2;
        this.g = s65Var;
        this.f = o65Var;
        this.d = ym7Var;
        this.e = wqbVar;
        this.h = wf4Var;
    }

    @Override
    public final void a(Object obj) {
        c61 c61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                s65 s65Var = (s65) obj3;
                wf4 wf4Var = (wf4) obj2;
                Boolean bool = (Boolean) obj;
                c61 c61Var2 = this.b;
                c61Var2.setEnabled(false);
                c61 c61Var3 = this.c;
                c61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    c61Var = c61Var3;
                } else {
                    c61Var = c61Var2;
                }
                c61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                ym7 ym7Var = this.d;
                wqb wqbVar = this.e;
                o65 o65Var = this.f;
                s65Var.e(o65Var, booleanValue, new g65(c61Var2, c61Var3, ym7Var, wqbVar, wf4Var, o65Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                c61 c61Var4 = this.b;
                c61Var4.setLoading(false);
                c61 c61Var5 = this.c;
                c61Var5.setLoading(false);
                ym7 ym7Var2 = this.d;
                if (str == null) {
                    ym7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    d41.c0(str);
                    return;
                } else {
                    d41.d0(str, ym7Var2.F, this.e);
                    o65 o65Var2 = this.f;
                    if (!o65Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c61Var4.setEnabled(z);
                    if (!o65Var2.n && !o65Var2.o) {
                        z2 = true;
                    }
                    c61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public e65(c61 c61Var, c61 c61Var2, ym7 ym7Var, boolean[] zArr, wqb wqbVar, o65 o65Var, boolean[] zArr2) {
        this.b = c61Var;
        this.c = c61Var2;
        this.d = ym7Var;
        this.g = zArr;
        this.e = wqbVar;
        this.f = o65Var;
        this.h = zArr2;
    }
}
