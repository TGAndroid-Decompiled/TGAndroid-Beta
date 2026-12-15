package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class pw8 extends cg9 {
    public final Context c;
    public final qw8 d;

    public pw8(qw8 qw8Var, Context context) {
        this.d = qw8Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 0 && i != 2 && i != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.e;
    }

    @Override
    public final int d(int i) {
        qw8 qw8Var = this.d;
        if (i == qw8Var.x) {
            return 4;
        }
        if (i == qw8Var.n) {
            return 3;
        }
        if (i == qw8Var.f) {
            return 2;
        }
        if (i != qw8Var.h && i != qw8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String M0;
        String M02;
        qw8 qw8Var = this.d;
        boolean z = qw8Var.E;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        vl5 vl5Var = (vl5) view;
                        if (i == qw8Var.n) {
                            if (z) {
                                vl5Var.setText(hi6.G(qw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                vl5Var.setText(hi6.M0(2131746484, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                bq6 bq6Var = (bq6) view;
                bq6Var.a(cyb.p6, cyb.o6);
                if (z) {
                    bq6Var.b(2131232109, 5, hi6.M0(2131753678, null), false);
                    return;
                } else {
                    hi6.M0(2131746512, null);
                    throw null;
                }
            }
            mvb mvbVar = (mvb) view;
            if (i == qw8Var.h) {
                if (z) {
                    mvbVar.setFixedSize(0);
                    mvbVar.setText(hi6.M0(2131753663, null));
                    return;
                }
                mvbVar.setFixedSize(8);
                mvbVar.setText(null);
                return;
            } else if (i == qw8Var.w) {
                mvbVar.setFixedSize(12);
                mvbVar.setText("");
                return;
            } else {
                return;
            }
        }
        eq6 eq6Var = (eq6) view;
        if (z) {
            long keyAt = qw8Var.getMessagesController().z0.keyAt(i - qw8Var.r);
            eq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = qw8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = hi6.M0(2131753143, null).substring(0, 1).toUpperCase() + hi6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = j4c.k(new StringBuilder("+"), X1.phone, vf8.g());
                        } else {
                            M02 = hi6.M0(2131747474, null);
                        }
                    }
                    if (i != qw8Var.s - 1) {
                        z2 = true;
                    }
                    eq6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = qw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = hi6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = hi6.M0(2131748360, null);
                } else if (!bf2.t0(M03)) {
                    M0 = hi6.M0(2131748359, null);
                } else {
                    M0 = hi6.M0(2131748356, null);
                }
                if (i != qw8Var.s - 1) {
                    z2 = true;
                }
                eq6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        vl5 vl5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        vl5 vl5Var2 = new vl5(this.c, cyb.F6, 21, 11, false, null);
                        vl5Var2.setHeight(43);
                        vl5Var = vl5Var2;
                    } else {
                        wub wubVar = new wub(viewGroup.getContext());
                        wubVar.k(hi6.M0(2131747557, null), false);
                        wubVar.g(-1, cyb.j7);
                        vl5Var = wubVar;
                    }
                } else {
                    vl5Var = new bq6(context, null);
                }
            } else {
                vl5Var = new mvb(context);
            }
        } else {
            eq6 eq6Var = new eq6(this.c, 7, 6, true, null);
            eq6Var.setDelegate(new x78(this, (byte) 16));
            vl5Var = eq6Var;
        }
        return new eh9(vl5Var);
    }
}
