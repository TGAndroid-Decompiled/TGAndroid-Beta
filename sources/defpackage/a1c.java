package defpackage;
public enum a1c extends x1c {
    public a1c() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char d = wk1Var.d();
        w0c w0cVar = x1c.k0;
        if (d != 0) {
            if (d != '-') {
                szb szbVar = x1c.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = xybVar.e;
                        sb.append("--!");
                        sb.append(d);
                        hzbVar.c = w0cVar;
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.i();
                    hzbVar.c = szbVar;
                    return;
                }
                hzbVar.i();
                hzbVar.c = szbVar;
                return;
            }
            xybVar.e.append("--!");
            hzbVar.c = x1c.l0;
            return;
        }
        hzbVar.m(this);
        StringBuilder sb2 = xybVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        hzbVar.c = w0cVar;
    }
}
