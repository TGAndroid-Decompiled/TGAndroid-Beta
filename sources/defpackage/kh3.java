package defpackage;
public final class kh3 implements Runnable {
    public final byte a;
    public final mh3 b;
    public final Runnable c;
    public final be3 d;

    public kh3(mh3 mh3Var, Runnable runnable, be3 be3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
        this.c = runnable;
        this.d = be3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final be3 be3Var = this.d;
        final Runnable runnable = this.c;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                mh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                mh3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        be3 be3Var2 = be3Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((oh3) be3Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((oh3) be3Var2.b).l(e2);
                                    return;
                                }
                            default:
                                oh3 oh3Var = (oh3) be3Var2.b;
                                try {
                                    runnable2.run();
                                    oh3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    oh3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
