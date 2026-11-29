package defpackage;
public enum eyb extends szb {
    public eyb() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String h = il1Var.h(szb.H0);
        xwb xwbVar = cxbVar.i;
        String str = xwbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        xwbVar.g = h;
        char d = il1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        nxb nxbVar = szb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        cxbVar.c = szb.a0;
                                        return;
                                    case '>':
                                        cxbVar.k();
                                        cxbVar.c = nxbVar;
                                        return;
                                    default:
                                        cxbVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            cxbVar.l(this);
                            cxbVar.c = nxbVar;
                            return;
                        }
                    } else {
                        cxbVar.c = szb.f0;
                        return;
                    }
                }
                cxbVar.m(this);
                cxbVar.i.u(d);
                return;
            }
            cxbVar.c = szb.Z;
            return;
        }
        cxbVar.m(this);
        cxbVar.i.u((char) 65533);
    }
}
