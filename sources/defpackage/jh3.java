package defpackage;
public final class jh3 implements Runnable {
    public final byte a;
    public final lh3 b;
    public final Runnable c;
    public final ae3 d;

    public jh3(lh3 lh3Var, Runnable runnable, ae3 ae3Var, byte b) {
        this.a = b;
        this.b = lh3Var;
        this.c = runnable;
        this.d = ae3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ae3 ae3Var = this.d;
        final Runnable runnable = this.c;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                lh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                lh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                lh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ae3 ae3Var2 = ae3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((nh3) ae3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((nh3) ae3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                nh3 nh3Var = (nh3) ae3Var2.b;
                                try {
                                    runnable2.run();
                                    nh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    nh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
