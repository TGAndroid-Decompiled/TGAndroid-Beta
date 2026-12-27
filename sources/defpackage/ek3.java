package defpackage;
public final class ek3 implements Runnable {
    public final byte a;
    public final gk3 b;
    public final Runnable c;
    public final hk3 d;

    public ek3(gk3 gk3Var, Runnable runnable, hk3 hk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = runnable;
        this.d = hk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final hk3 hk3Var = this.d;
        final Runnable runnable = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                gk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                gk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        hk3 hk3Var2 = hk3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jk3) hk3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jk3) hk3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                jk3 jk3Var = (jk3) hk3Var2.b;
                                try {
                                    runnable2.run();
                                    jk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
