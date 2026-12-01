package defpackage;
public enum v0c extends x1c {
    public v0c() {
        super("CommentStartDash", 45);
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
                        xybVar.e.append(d);
                        hzbVar.c = w0cVar;
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.i();
                    hzbVar.c = szbVar;
                    return;
                }
                hzbVar.m(this);
                hzbVar.i();
                hzbVar.c = szbVar;
                return;
            }
            hzbVar.c = x1c.j0;
            return;
        }
        hzbVar.m(this);
        xybVar.e.append((char) 65533);
        hzbVar.c = w0cVar;
    }
}
