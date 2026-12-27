package defpackage;

import org.telegram.ui.ActionBar.e;
public final class mg implements Runnable {
    public final byte a;
    public final cl b;
    public final df c;
    public final e d;

    public mg(cl clVar, df dfVar, e eVar, byte b) {
        this.a = b;
        this.b = clVar;
        this.c = dfVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        df dfVar = this.c;
        cl clVar = this.b;
        switch (b) {
            case 0:
                an.h3(new mg(clVar, dfVar, eVar, (byte) 1));
                return;
            default:
                dl.b0(clVar, dfVar, eVar);
                return;
        }
    }
}
