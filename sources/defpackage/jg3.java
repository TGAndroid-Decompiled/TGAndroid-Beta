package defpackage;
public final class jg3 implements Runnable {
    public final byte a;
    public final lg3 b;
    public final Runnable c;
    public final xu9 d;

    public jg3(lg3 lg3Var, Runnable runnable, xu9 xu9Var, byte b) {
        this.a = b;
        this.b = lg3Var;
        this.c = runnable;
        this.d = xu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final xu9 xu9Var = this.d;
        final Runnable runnable = this.c;
        lg3 lg3Var = this.b;
        switch (b) {
            case 0:
                lg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                lg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                lg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        xu9 xu9Var2 = xu9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ng3) xu9Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ng3) xu9Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ng3 ng3Var = (ng3) xu9Var2.b;
                                try {
                                    runnable2.run();
                                    ng3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ng3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
