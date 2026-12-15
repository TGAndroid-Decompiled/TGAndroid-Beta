package defpackage;

import android.content.DialogInterface;
public final class ap0 implements Runnable {
    public final byte a;
    public final jp0 b;

    public ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                bm.w1(jp0Var.j1);
                return;
            case 1:
                sv7.f(glc.t0).k(195, jp0Var.S1, Boolean.TRUE);
                return;
            case 2:
                sv7.f(glc.t0).k(195, jp0Var.S1, Boolean.FALSE);
                return;
            case 3:
                fu8 fu8Var = new fu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                fu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                fu8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                fu8Var.show();
                return;
            default:
                fu8 fu8Var2 = new fu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                fu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                fu8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                fu8Var2.show();
                return;
        }
    }
}
