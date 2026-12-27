package defpackage;

import android.content.DialogInterface;
public final class mq0 implements Runnable {
    public final byte a;
    public final vq0 b;

    public mq0(vq0 vq0Var, byte b) {
        this.a = b;
        this.b = vq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final vq0 vq0Var = this.b;
        switch (b) {
            case 0:
                an.x1(vq0Var.m1);
                return;
            case 1:
                e38.f(mfe.w0).k(195, vq0Var.V1, Boolean.TRUE);
                return;
            case 2:
                e38.f(mfe.w0).k(195, vq0Var.V1, Boolean.FALSE);
                return;
            case 3:
                j29 j29Var = new j29(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j29Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b2) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                j29Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b2) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                j29Var.show();
                return;
            default:
                j29 j29Var2 = new j29(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j29Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b2) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                j29Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b2) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                j29Var2.show();
                return;
        }
    }
}
