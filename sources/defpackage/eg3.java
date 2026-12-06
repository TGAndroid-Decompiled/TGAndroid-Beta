package defpackage;
public final class eg3 implements Runnable {
    public final byte a;
    public final gg3 b;
    public final Runnable c;
    public final bu9 d;

    public eg3(gg3 gg3Var, Runnable runnable, bu9 bu9Var, byte b) {
        this.a = b;
        this.b = gg3Var;
        this.c = runnable;
        this.d = bu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final bu9 bu9Var = this.d;
        final Runnable runnable = this.c;
        gg3 gg3Var = this.b;
        switch (b) {
            case 0:
                gg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                gg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                gg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bu9 bu9Var2 = bu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ig3) bu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ig3) bu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ig3 ig3Var = (ig3) bu9Var2.b;
                                try {
                                    runnable2.run();
                                    ig3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ig3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
