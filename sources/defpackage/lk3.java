package defpackage;
public final class lk3 implements Runnable {
    public final byte a;
    public final nk3 b;
    public final Runnable c;
    public final bw6 d;

    public lk3(nk3 nk3Var, Runnable runnable, bw6 bw6Var, byte b) {
        this.a = b;
        this.b = nk3Var;
        this.c = runnable;
        this.d = bw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final bw6 bw6Var = this.d;
        final Runnable runnable = this.c;
        nk3 nk3Var = this.b;
        switch (b) {
            case 0:
                nk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                nk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                nk3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        bw6 bw6Var2 = bw6Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pk3) bw6Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pk3) bw6Var2.a).l(e2);
                                    return;
                                }
                            default:
                                pk3 pk3Var = (pk3) bw6Var2.a;
                                try {
                                    runnable2.run();
                                    pk3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pk3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
