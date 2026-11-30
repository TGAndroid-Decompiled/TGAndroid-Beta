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
                gl.u1(ao0Var.n1);
                return;
            case 1:
                ep7.f(pdc.t0).k(194, ao0Var.W1, Boolean.TRUE);
                return;
            case 2:
                ep7.f(pdc.t0).k(194, ao0Var.W1, Boolean.FALSE);
                return;
            case 3:
                on8 on8Var = new on8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                on8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                on8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                on8Var.show();
                return;
            default:
                on8 on8Var2 = new on8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                on8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                on8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b2) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                on8Var2.show();
                return;
        }
    }
}
