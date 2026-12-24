package defpackage;
public enum jfc extends rhc {
    public jfc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d != '!') {
            if (d != '/') {
                bfcVar.h("<");
                on1Var.q();
                bfcVar.c = rhc.f;
                return;
            }
            bfcVar.e();
            bfcVar.c = rhc.K;
            return;
        }
        bfcVar.h("<!");
        bfcVar.c = rhc.M;
    }
}
