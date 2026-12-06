package defpackage;

import android.content.DialogInterface;
public final class uo0 implements Runnable {
    public final byte a;
    public final dp0 b;

    public uo0(dp0 dp0Var, byte b) {
        this.a = b;
        this.b = dp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final dp0 dp0Var = this.b;
        switch (b) {
            case 0:
                ul.v1(dp0Var.j1);
                return;
            case 1:
                yt7.f(uic.t0).k(195, dp0Var.S1, Boolean.TRUE);
                return;
            case 2:
                yt7.f(uic.t0).k(195, dp0Var.S1, Boolean.FALSE);
                return;
            case 3:
                gs8 gs8Var = new gs8(dp0Var.n1, dp0Var.a, null, dp0Var.H0);
                gs8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b2) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                gs8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b2) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                gs8Var.show();
                return;
            default:
                gs8 gs8Var2 = new gs8(dp0Var.n1, dp0Var.a, null, dp0Var.H0);
                gs8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b2) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                gs8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b2) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                gs8Var2.show();
                return;
        }
    }
}
