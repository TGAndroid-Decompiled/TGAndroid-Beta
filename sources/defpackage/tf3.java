package defpackage;
public final class tf3 implements Runnable {
    public final byte a;
    public final vf3 b;
    public final Runnable c;
    public final b93 d;

    public tf3(vf3 vf3Var, Runnable runnable, b93 b93Var, byte b) {
        this.a = b;
        this.b = vf3Var;
        this.c = runnable;
        this.d = b93Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final b93 b93Var = this.d;
        final Runnable runnable = this.c;
        vf3 vf3Var = this.b;
        switch (b) {
            case 0:
                vf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                vf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                vf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        b93 b93Var2 = b93Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((xf3) b93Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((xf3) b93Var2.a).l(e2);
                                    return;
                                }
                            default:
                                xf3 xf3Var = (xf3) b93Var2.a;
                                try {
                                    runnable2.run();
                                    xf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    xf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
