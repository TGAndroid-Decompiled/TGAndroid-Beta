package defpackage;
public final class if3 implements Runnable {
    public final byte a;
    public final kf3 b;
    public final Runnable c;
    public final jcd d;

    public if3(kf3 kf3Var, Runnable runnable, jcd jcdVar, byte b) {
        this.a = b;
        this.b = kf3Var;
        this.c = runnable;
        this.d = jcdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final jcd jcdVar = this.d;
        final Runnable runnable = this.c;
        kf3 kf3Var = this.b;
        switch (b) {
            case 0:
                kf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                kf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                kf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jcd jcdVar2 = jcdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((mf3) jcdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((mf3) jcdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                mf3 mf3Var = (mf3) jcdVar2.b;
                                try {
                                    runnable2.run();
                                    mf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    mf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
