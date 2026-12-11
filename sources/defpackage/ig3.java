package defpackage;
public final class ig3 implements Runnable {
    public final byte a;
    public final kg3 b;
    public final Runnable c;
    public final a55 d;

    public ig3(kg3 kg3Var, Runnable runnable, a55 a55Var, byte b) {
        this.a = b;
        this.b = kg3Var;
        this.c = runnable;
        this.d = a55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final a55 a55Var = this.d;
        final Runnable runnable = this.c;
        kg3 kg3Var = this.b;
        switch (b) {
            case 0:
                kg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                kg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                kg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        a55 a55Var2 = a55Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mg3) a55Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mg3) a55Var2.a).l(e2);
                                    return;
                                }
                            default:
                                mg3 mg3Var = (mg3) a55Var2.a;
                                try {
                                    runnable2.run();
                                    mg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
