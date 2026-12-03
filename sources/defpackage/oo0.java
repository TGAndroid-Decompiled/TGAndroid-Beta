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
                ds7.f(xgc.t0).k(193, xo0Var.S1, Boolean.TRUE);
                return;
            case 2:
                ds7.f(xgc.t0).k(193, xo0Var.S1, Boolean.FALSE);
                return;
            case 3:
                pq8 pq8Var = new pq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                pq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pq8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pq8Var.show();
                return;
            default:
                pq8 pq8Var2 = new pq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                pq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pq8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b2) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pq8Var2.show();
                return;
        }
    }
}
