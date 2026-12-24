package defpackage;
public final class rg3 implements Runnable {
    public final byte a;
    public final tg3 b;
    public final Runnable c;
    public final mnd d;

    public rg3(tg3 tg3Var, Runnable runnable, mnd mndVar, byte b) {
        this.a = b;
        this.b = tg3Var;
        this.c = runnable;
        this.d = mndVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final mnd mndVar = this.d;
        final Runnable runnable = this.c;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                tg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                tg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                tg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        mnd mndVar2 = mndVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((vg3) mndVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((vg3) mndVar2.b).l(e2);
                                    return;
                                }
                            default:
                                vg3 vg3Var = (vg3) mndVar2.b;
                                try {
                                    runnable2.run();
                                    vg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    vg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
