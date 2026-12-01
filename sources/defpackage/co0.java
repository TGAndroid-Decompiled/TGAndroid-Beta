package defpackage;

import android.content.DialogInterface;
public final class co0 implements Runnable {
    public final byte a;
    public final lo0 b;

    public co0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                gl.u1(lo0Var.j1);
                return;
            case 1:
                kr7.f(yfc.t0).k(193, lo0Var.S1, Boolean.TRUE);
                return;
            case 2:
                kr7.f(yfc.t0).k(193, lo0Var.S1, Boolean.FALSE);
                return;
            case 3:
                xp8 xp8Var = new xp8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                xp8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                xp8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                xp8Var.show();
                return;
            default:
                xp8 xp8Var2 = new xp8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                xp8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                xp8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b2) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                xp8Var2.show();
                return;
        }
    }
}
