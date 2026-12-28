package defpackage;
public final class hfb implements Runnable {
    public final byte a;
    public final zfb b;
    public final bl2 c;

    public hfb(zfb zfbVar, bl2 bl2Var, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = bl2Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        bl2 bl2Var = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                if (!zfbVar.i) {
                    zfbVar.f = bl2Var;
                    zfbVar.a();
                    Runnable runnable2 = zfbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (bl2Var != null) {
                    zfb.M = zfbVar.b;
                    zfb.N = bl2Var;
                }
                if (!zfbVar.i) {
                    zfbVar.f = bl2Var;
                    if (bl2Var != null && (runnable = zfbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
