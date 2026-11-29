package defpackage;
public enum nzb extends szb {
    public nzb() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String c;
        StringBuilder sb = cxbVar.h;
        String[] strArr = il1Var.h;
        char[] cArr = il1Var.a;
        int p = il1Var.p("]]>");
        if (p != -1) {
            c = il1.c(cArr, strArr, il1Var.e, p);
            il1Var.e += p;
        } else {
            il1Var.b();
            int i = il1Var.e;
            c = il1.c(cArr, strArr, i, il1Var.c - i);
            il1Var.e = il1Var.c;
        }
        sb.append(c);
        if (!il1Var.k("]]>") && !il1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? ew5Var = new ew5(5, (byte) 2);
        ew5Var.e = sb2;
        cxbVar.g(ew5Var);
        cxbVar.c = szb.a;
    }
}
