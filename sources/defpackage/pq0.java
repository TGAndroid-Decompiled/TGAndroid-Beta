package defpackage;

import android.content.DialogInterface;
public final class pq0 implements Runnable {
    public final byte a;
    public final yq0 b;

    public pq0(yq0 yq0Var, byte b) {
        this.a = b;
        this.b = yq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final yq0 yq0Var = this.b;
        switch (b) {
            case 0:
                cn.x1(yq0Var.m1);
                return;
            case 1:
                v28.f(yuc.w0).k(195, yq0Var.V1, Boolean.TRUE);
                return;
            case 2:
                v28.f(yuc.w0).k(195, yq0Var.V1, Boolean.FALSE);
                return;
            case 3:
                n19 n19Var = new n19(yq0Var.q1, yq0Var.a, null, yq0Var.K0);
                n19Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b2) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n19Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b2) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n19Var.show();
                return;
            default:
                n19 n19Var2 = new n19(yq0Var.q1, yq0Var.a, null, yq0Var.K0);
                n19Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b2) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n19Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b2) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                n19Var2.show();
                return;
        }
    }
}
