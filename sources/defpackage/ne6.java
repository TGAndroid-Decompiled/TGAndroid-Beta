package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class ne6 implements r26, r88 {
    public final rjf a;

    public ne6(rjf rjfVar) {
        this.a = rjfVar;
    }

    @Override
    public final void d(int i) {
        rjf rjfVar = this.a;
        if (i == 1) {
            rjfVar.a(Boolean.TRUE, null);
        } else if (i != 3) {
            rjfVar.a(Boolean.FALSE, null);
        }
    }

    @Override
    public final void m(Exception exc) {
        int i = LocalTranslate.a;
        pm.h3(new x65(this.a, (byte) 1));
    }
}
