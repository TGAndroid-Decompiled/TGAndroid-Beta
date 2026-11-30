package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bt1 extends ye8 {
    public final cv1 a;

    public bt1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.a.c7(y57Var, fileLocation, i, z, false);
    }
}
