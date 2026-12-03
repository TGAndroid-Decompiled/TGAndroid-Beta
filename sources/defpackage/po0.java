package defpackage;

import android.content.DialogInterface;
public final class po0 implements Runnable {
    public final byte a;
    public final yo0 b;

    public po0(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                pl.v1(yo0Var.j1);
                return;
            case 1:
                es7.f(ygc.t0).k(193, yo0Var.S1, Boolean.TRUE);
                return;
            case 2:
                es7.f(ygc.t0).k(193, yo0Var.S1, Boolean.FALSE);
                return;
            case 3:
                qq8 qq8Var = new qq8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                qq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b2) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(false);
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
                        yo0 yo0Var2 = yo0Var;
                        switch (b2) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                qq8Var.show();
                return;
            default:
                qq8 qq8Var2 = new qq8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                qq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b2) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(false);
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
                        yo0 yo0Var2 = yo0Var;
                        switch (b2) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(true);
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
