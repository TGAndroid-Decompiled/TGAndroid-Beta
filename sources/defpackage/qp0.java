package defpackage;

import android.content.DialogInterface;
public final class qp0 implements Runnable {
    public final byte a;
    public final zp0 b;

    public qp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                cm.w1(zp0Var.m1);
                return;
            case 1:
                v18.f(ztc.w0).k(195, zp0Var.V1, Boolean.TRUE);
                return;
            case 2:
                v18.f(ztc.w0).k(195, zp0Var.V1, Boolean.FALSE);
                return;
            case 3:
                z09 z09Var = new z09(zp0Var.q1, zp0Var.a, null, zp0Var.K0);
                z09Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b2) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                z09Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b2) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                z09Var.show();
                return;
            default:
                z09 z09Var2 = new z09(zp0Var.q1, zp0Var.a, null, zp0Var.K0);
                z09Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b2) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                z09Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b2) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                z09Var2.show();
                return;
        }
    }
}
