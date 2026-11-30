package defpackage;
public final class ie3 implements Runnable {
    public final byte a;
    public final ke3 b;
    public final Runnable c;
    public final wbd d;

    public ie3(ke3 ke3Var, Runnable runnable, wbd wbdVar, byte b) {
        this.a = b;
        this.b = ke3Var;
        this.c = runnable;
        this.d = wbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final wbd wbdVar = this.d;
        final Runnable runnable = this.c;
        ke3 ke3Var = this.b;
        switch (b) {
            case 0:
                ke3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                ke3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ke3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        wbd wbdVar2 = wbdVar;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((me3) wbdVar2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((me3) wbdVar2.b).l(e2);
                                    return;
                                }
                            default:
                                me3 me3Var = (me3) wbdVar2.b;
                                try {
                                    runnable2.run();
                                    me3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    me3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
