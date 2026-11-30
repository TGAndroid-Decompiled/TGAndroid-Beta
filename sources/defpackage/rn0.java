package defpackage;

import android.content.DialogInterface;
public final class rn0 implements Runnable {
    public final byte a;
    public final ao0 b;

    public rn0(ao0 ao0Var, byte b) {
        this.a = b;
        this.b = ao0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ao0 ao0Var = this.b;
        switch (b) {
            case 0:
                hl.u1(ao0Var.n1);
                return;
            case 1:
                lq7.f(wec.t0).k(193, ao0Var.W1, Boolean.TRUE);
                return;
            case 2:
                lq7.f(wec.t0).k(193, ao0Var.W1, Boolean.FALSE);
                return;
            case 3:
                wo8 wo8Var = new wo8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                wo8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wo8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wo8Var.show();
                return;
            default:
                wo8 wo8Var2 = new wo8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                wo8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wo8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wo8Var2.show();
                return;
        }
    }
}
