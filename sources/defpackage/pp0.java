package defpackage;

import android.content.DialogInterface;
public final class pp0 implements Runnable {
    public final byte a;
    public final yp0 b;

    public pp0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                nm.x1(yp0Var.m1);
                return;
            case 1:
                ex7.f(t9f.w0).k(195, yp0Var.V1, Boolean.TRUE);
                return;
            case 2:
                ex7.f(t9f.w0).k(195, yp0Var.V1, Boolean.FALSE);
                return;
            case 3:
                pv8 pv8Var = new pv8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                pv8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b2) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pv8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b2) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pv8Var.show();
                return;
            default:
                pv8 pv8Var2 = new pv8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                pv8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b2) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pv8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b2) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                pv8Var2.show();
                return;
        }
    }
}
