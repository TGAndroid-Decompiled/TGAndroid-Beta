package defpackage;
public final class jj3 implements Runnable {
    public final byte a;
    public final lj3 b;
    public final Runnable c;
    public final uu6 d;

    public jj3(lj3 lj3Var, Runnable runnable, uu6 uu6Var, byte b) {
        this.a = b;
        this.b = lj3Var;
        this.c = runnable;
        this.d = uu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final uu6 uu6Var = this.d;
        final Runnable runnable = this.c;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                lj3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                lj3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                lj3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu6 uu6Var2 = uu6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nj3) uu6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nj3) uu6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                nj3 nj3Var = (nj3) uu6Var2.a;
                                try {
                                    runnable2.run();
                                    nj3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nj3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
