package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ir8 extends qa9 {
    public final Context c;
    public final jr8 d;

    public ir8(jr8 jr8Var, Context context) {
        this.d = jr8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        jr8 jr8Var = this.d;
        if (i == jr8Var.x) {
            return 4;
        }
        if (i == jr8Var.n) {
            return 3;
        }
        if (i == jr8Var.f) {
            return 2;
        }
        if (i != jr8Var.h && i != jr8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String M0;
        String M02;
        jr8 jr8Var = this.d;
        boolean z = jr8Var.E;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        oh5 oh5Var = (oh5) view;
                        if (i == jr8Var.n) {
                            if (z) {
                                oh5Var.setText(xd6.G(jr8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                oh5Var.setText(xd6.M0(2131746561, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                rl6 rl6Var = (rl6) view;
                rl6Var.a(xrb.v6, xrb.u6);
                if (z) {
                    rl6Var.b(2131232107, 5, xd6.M0(2131753677, null), false);
                    return;
                } else {
                    xd6.M0(2131746589, null);
                    throw null;
                }
            }
            fpb fpbVar = (fpb) view;
            if (i == jr8Var.h) {
                if (z) {
                    fpbVar.setFixedSize(0);
                    fpbVar.setText(xd6.M0(2131753662, null));
                    return;
                }
                fpbVar.setFixedSize(8);
                fpbVar.setText(null);
                return;
            } else if (i == jr8Var.w) {
                fpbVar.setFixedSize(12);
                fpbVar.setText("");
                return;
            } else {
                return;
            }
        }
        ul6 ul6Var = (ul6) view;
        if (z) {
            long keyAt = jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r);
            ul6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = jr8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = xd6.M0(2131753141, null).substring(0, 1).toUpperCase() + xd6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = irb.l(new StringBuilder("+"), X1.phone, ka8.f());
                        } else {
                            M02 = xd6.M0(2131747551, null);
                        }
                    }
                    if (i != jr8Var.s - 1) {
                        z2 = true;
                    }
                    ul6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = jr8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = xd6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = xd6.M0(2131748388, null);
                } else if (!gd2.t0(M03)) {
                    M0 = xd6.M0(2131748387, null);
                } else {
                    M0 = xd6.M0(2131748384, null);
                }
                if (i != jr8Var.s - 1) {
                    z2 = true;
                }
                ul6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        oh5 oh5Var;
        FrameLayout fpbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        oh5 oh5Var2 = new oh5(this.c, xrb.L6, 21, 11, false, null);
                        oh5Var2.setHeight(43);
                        oh5Var = oh5Var2;
                    } else {
                        pob pobVar = new pob(viewGroup.getContext());
                        pobVar.k(xd6.M0(2131747634, null), false);
                        pobVar.g(-1, xrb.p7);
                        oh5Var = pobVar;
                    }
                } else {
                    fpbVar = new rl6(context);
                }
            } else {
                fpbVar = new fpb(context);
            }
            oh5Var = fpbVar;
        } else {
            ul6 ul6Var = new ul6(this.c, 7, 6, true, null);
            ul6Var.setDelegate(new o28(this, (byte) 16));
            oh5Var = ul6Var;
        }
        return new ub9(oh5Var);
    }
}
