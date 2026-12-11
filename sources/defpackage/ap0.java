package defpackage;

import android.content.DialogInterface;
public final class ap0 implements Runnable {
    public final byte a;
    public final jp0 b;

    public ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                am.w1(jp0Var.j1);
                return;
            case 1:
                ru7.f(djc.t0).k(195, jp0Var.S1, Boolean.TRUE);
                return;
            case 2:
                ru7.f(djc.t0).k(195, jp0Var.S1, Boolean.FALSE);
                return;
            case 3:
                bt8 bt8Var = new bt8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bt8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                bt8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                bt8Var.show();
                return;
            default:
                bt8 bt8Var2 = new bt8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bt8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                bt8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                bt8Var2.show();
                return;
        }
    }
}
