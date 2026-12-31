package defpackage;

import android.content.DialogInterface;
public final class ip0 implements Runnable {
    public final byte a;
    public final rp0 b;

    public ip0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                pm.x1(rp0Var.m1);
                return;
            case 1:
                ws7.f(zhf.w0).k(195, rp0Var.V1, Boolean.TRUE);
                return;
            case 2:
                ws7.f(zhf.w0).k(195, rp0Var.V1, Boolean.FALSE);
                return;
            case 3:
                sq8 sq8Var = new sq8(rp0Var.q1, rp0Var.a, null, rp0Var.K0);
                sq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b2) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                sq8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b2) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                sq8Var.show();
                return;
            default:
                sq8 sq8Var2 = new sq8(rp0Var.q1, rp0Var.a, null, rp0Var.K0);
                sq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b2) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                sq8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b2) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                sq8Var2.show();
                return;
        }
    }
}
