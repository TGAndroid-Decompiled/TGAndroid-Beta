package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class gp1 implements RequestDelegate {
    public final byte a;
    public final wu1 b;
    public final mkb c;
    public final s8d d;

    public gp1(wu1 wu1Var, mkb mkbVar, s8d s8dVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = mkbVar;
        this.d = s8dVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        s8d s8dVar = this.d;
        mkb mkbVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new lp1(wu1Var, mkbVar, jxbVar, s8dVar));
                return;
            default:
                pm.h3(new lp1(wu1Var, jxbVar, mkbVar, s8dVar));
                return;
        }
    }
}
