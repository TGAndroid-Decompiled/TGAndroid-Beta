package defpackage;
public final class ff3 implements Runnable {
    public final byte a;
    public final hf3 b;
    public final Runnable c;
    public final l25 d;

    public ff3(hf3 hf3Var, Runnable runnable, l25 l25Var, byte b) {
        this.a = b;
        this.b = hf3Var;
        this.c = runnable;
        this.d = l25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final l25 l25Var = this.d;
        final Runnable runnable = this.c;
        hf3 hf3Var = this.b;
        switch (b) {
            case 0:
                hf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                hf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                hf3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l25 l25Var2 = l25Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((jf3) l25Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((jf3) l25Var2.a).l(e2);
                                    return;
                                }
                            default:
                                jf3 jf3Var = (jf3) l25Var2.a;
                                try {
                                    runnable2.run();
                                    jf3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    jf3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
