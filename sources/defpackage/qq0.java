package defpackage;

import android.content.DialogInterface;
public final class qq0 implements Runnable {
    public final byte a;
    public final zq0 b;

    public qq0(zq0 zq0Var, byte b) {
        this.a = b;
        this.b = zq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final zq0 zq0Var = this.b;
        switch (b) {
            case 0:
                cn.x1(zq0Var.m1);
                return;
            case 1:
                j38.f(hwc.w0).k(195, zq0Var.V1, Boolean.TRUE);
                return;
            case 2:
                j38.f(hwc.w0).k(195, zq0Var.V1, Boolean.FALSE);
                return;
            case 3:
                n29 n29Var = new n29(zq0Var.q1, zq0Var.a, null, zq0Var.K0);
                n29Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b2) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n29Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b2) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n29Var.show();
                return;
            default:
                n29 n29Var2 = new n29(zq0Var.q1, zq0Var.a, null, zq0Var.K0);
                n29Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b2) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n29Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b2) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n29Var2.show();
                return;
        }
    }
}
