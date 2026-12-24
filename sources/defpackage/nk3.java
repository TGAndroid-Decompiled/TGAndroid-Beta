package defpackage;
public final class nk3 implements Runnable {
    public final byte a;
    public final pk3 b;
    public final Runnable c;
    public final ew6 d;

    public nk3(pk3 pk3Var, Runnable runnable, ew6 ew6Var, byte b) {
        this.a = b;
        this.b = pk3Var;
        this.c = runnable;
        this.d = ew6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ew6 ew6Var = this.d;
        final Runnable runnable = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                pk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                pk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                pk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ew6 ew6Var2 = ew6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((rk3) ew6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((rk3) ew6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                rk3 rk3Var = (rk3) ew6Var2.a;
                                try {
                                    runnable2.run();
                                    rk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    rk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
