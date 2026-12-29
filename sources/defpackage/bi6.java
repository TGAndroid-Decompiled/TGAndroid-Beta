package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class bi6 implements c66, gd8 {
    public final nbf a;

    public bi6(nbf nbfVar) {
        this.a = nbfVar;
    }

    @Override
    public final void d(int i) {
        nbf nbfVar = this.a;
        if (i == 1) {
            nbfVar.a(Boolean.TRUE, null);
        } else if (i != 3) {
            nbfVar.a(Boolean.FALSE, null);
        }
    }

    @Override
    public final void l(Exception exc) {
        int i = LocalTranslate.a;
        nm.h3(new r95(this.a, (byte) 1));
    }
}
