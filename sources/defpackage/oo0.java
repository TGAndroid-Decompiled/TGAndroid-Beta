package defpackage;

import android.content.DialogInterface;
public final class oo0 implements Runnable {
    public final byte a;
    public final xo0 b;

    public oo0(xo0 xo0Var, byte b) {
        this.a = b;
        this.b = xo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final xo0 xo0Var = this.b;
        switch (b) {
            case 0:
                ol.u1(xo0Var.j1);
                return;
            case 1:
                es7.f(ygc.t0).k(193, xo0Var.S1, Boolean.TRUE);
                return;
            case 2:
                es7.f(ygc.t0).k(193, xo0Var.S1, Boolean.FALSE);
                return;
            case 3:
                qq8 qq8Var = new qq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                qq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                qq8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                qq8Var.show();
                return;
            default:
                qq8 qq8Var2 = new qq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                qq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                qq8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                qq8Var2.show();
                return;
        }
    }
}
