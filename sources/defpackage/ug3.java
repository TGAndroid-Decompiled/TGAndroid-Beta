package defpackage;
public final class ug3 implements Runnable {
    public final byte a;
    public final wg3 b;
    public final Runnable c;
    public final yi9 d;

    public ug3(wg3 wg3Var, Runnable runnable, yi9 yi9Var, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = runnable;
        this.d = yi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final yi9 yi9Var = this.d;
        final Runnable runnable = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                wg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yi9 yi9Var2 = yi9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) yi9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) yi9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) yi9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                wg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yi9 yi9Var2 = yi9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) yi9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) yi9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) yi9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                wg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        yi9 yi9Var2 = yi9Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((yg3) yi9Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((yg3) yi9Var2.a).l(e2);
                                    return;
                                }
                            default:
                                yg3 yg3Var = (yg3) yi9Var2.a;
                                try {
                                    runnable2.run();
                                    yg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    yg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
