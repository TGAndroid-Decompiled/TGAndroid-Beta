package defpackage;

import android.content.DialogInterface;
public final class ro0 implements Runnable {
    public final byte a;
    public final ap0 b;

    public ro0(ap0 ap0Var, byte b) {
        this.a = b;
        this.b = ap0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ap0 ap0Var = this.b;
        switch (b) {
            case 0:
                hm.t1(ap0Var.n1);
                return;
            case 1:
                op7.f(aec.t0).k(193, ap0Var.W1, Boolean.TRUE);
                return;
            case 2:
                op7.f(aec.t0).k(193, ap0Var.W1, Boolean.FALSE);
                return;
            case 3:
                wn8 wn8Var = new wn8(ap0Var.r1, ap0Var.a, null, ap0Var.J0);
                wn8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b2) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wn8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b2) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wn8Var.show();
                return;
            default:
                wn8 wn8Var2 = new wn8(ap0Var.r1, ap0Var.a, null, ap0Var.J0);
                wn8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b2) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wn8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b2) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                wn8Var2.show();
                return;
        }
    }
}
