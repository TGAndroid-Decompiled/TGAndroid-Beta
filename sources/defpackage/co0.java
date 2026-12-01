package defpackage;

import android.content.DialogInterface;
public final class co0 implements Runnable {
    public final byte a;
    public final lo0 b;

    public co0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                gl.u1(lo0Var.j1);
                return;
            case 1:
                nr7.f(bgc.t0).k(193, lo0Var.S1, Boolean.TRUE);
                return;
            case 2:
                nr7.f(bgc.t0).k(193, lo0Var.S1, Boolean.FALSE);
                return;
            case 3:
                aq8 aq8Var = new aq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                aq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                aq8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                aq8Var.show();
                return;
            default:
                aq8 aq8Var2 = new aq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                aq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                aq8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                aq8Var2.show();
                return;
        }
    }
}
