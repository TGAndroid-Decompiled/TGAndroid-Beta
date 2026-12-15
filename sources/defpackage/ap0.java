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
                rv7.f(dlc.t0).k(195, jp0Var.S1, Boolean.TRUE);
                return;
            case 2:
                rv7.f(dlc.t0).k(195, jp0Var.S1, Boolean.FALSE);
                return;
            case 3:
                eu8 eu8Var = new eu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                eu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                eu8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                eu8Var.show();
                return;
            default:
                eu8 eu8Var2 = new eu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                eu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                eu8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b2) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                eu8Var2.show();
                return;
        }
    }
}
