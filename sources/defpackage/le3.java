package defpackage;
public final class le3 implements Runnable {
    public final byte a;
    public final ne3 b;
    public final Runnable c;
    public final pdd d;

    public le3(ne3 ne3Var, Runnable runnable, pdd pddVar, byte b) {
        this.a = b;
        this.b = ne3Var;
        this.c = runnable;
        this.d = pddVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final pdd pddVar = this.d;
        final Runnable runnable = this.c;
        ne3 ne3Var = this.b;
        switch (b) {
            case 0:
                ne3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                ne3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ne3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        pdd pddVar2 = pddVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((pe3) pddVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((pe3) pddVar2.b).l(e2);
                                    return;
                                }
                            default:
                                pe3 pe3Var = (pe3) pddVar2.b;
                                try {
                                    runnable2.run();
                                    pe3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    pe3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
