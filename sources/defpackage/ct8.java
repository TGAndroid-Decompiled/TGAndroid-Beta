package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ct8 extends lc9 {
    public final Context c;
    public final dt8 d;

    public ct8(dt8 dt8Var, Context context) {
        this.d = dt8Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        dt8 dt8Var = this.d;
        if (i == dt8Var.x) {
            return 4;
        }
        if (i == dt8Var.n) {
            return 3;
        }
        if (i == dt8Var.f) {
            return 2;
        }
        if (i != dt8Var.h && i != dt8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String M0;
        String M02;
        dt8 dt8Var = this.d;
        boolean z = dt8Var.E;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        gj5 gj5Var = (gj5) view;
                        if (i == dt8Var.n) {
                            if (z) {
                                gj5Var.setText(pf6.G(dt8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                gj5Var.setText(pf6.M0(2131746556, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                in6 in6Var = (in6) view;
                in6Var.a(xtb.v6, xtb.u6);
                if (z) {
                    in6Var.b(2131232107, 5, pf6.M0(2131753677, null), false);
                    return;
                } else {
                    pf6.M0(2131746584, null);
                    throw null;
                }
            }
            grb grbVar = (grb) view;
            if (i == dt8Var.h) {
                if (z) {
                    grbVar.setFixedSize(0);
                    grbVar.setText(pf6.M0(2131753662, null));
                    return;
                }
                grbVar.setFixedSize(8);
                grbVar.setText(null);
                return;
            } else if (i == dt8Var.w) {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            } else {
                return;
            }
        }
        ln6 ln6Var = (ln6) view;
        if (z) {
            long keyAt = dt8Var.getMessagesController().x0.keyAt(i - dt8Var.r);
            ln6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = dt8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = pf6.M0(2131753141, null).substring(0, 1).toUpperCase() + pf6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = utb.k(new StringBuilder("+"), X1.phone, fc8.f());
                        } else {
                            M02 = pf6.M0(2131747546, null);
                        }
                    }
                    if (i != dt8Var.s - 1) {
                        z2 = true;
                    }
                    ln6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = dt8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = pf6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = pf6.M0(2131748385, null);
                } else if (!ne2.t0(M03)) {
                    M0 = pf6.M0(2131748384, null);
                } else {
                    M0 = pf6.M0(2131748381, null);
                }
                if (i != dt8Var.s - 1) {
                    z2 = true;
                }
                ln6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        gj5 gj5Var;
        FrameLayout grbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        gj5 gj5Var2 = new gj5(this.c, xtb.L6, 21, 11, false, null);
                        gj5Var2.setHeight(43);
                        gj5Var = gj5Var2;
                    } else {
                        qqb qqbVar = new qqb(viewGroup.getContext());
                        qqbVar.k(pf6.M0(2131747629, null), false);
                        qqbVar.g(-1, xtb.p7);
                        gj5Var = qqbVar;
                    }
                } else {
                    grbVar = new in6(context);
                }
            } else {
                grbVar = new grb(context);
            }
            gj5Var = grbVar;
        } else {
            ln6 ln6Var = new ln6(this.c, 7, 6, true, null);
            ln6Var.setDelegate(new i48(this, (byte) 16));
            gj5Var = ln6Var;
        }
        return new pd9(gj5Var);
    }
}
