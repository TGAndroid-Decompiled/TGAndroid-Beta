package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class js8 extends pb9 {
    public final Context c;
    public final ks8 d;

    public js8(ks8 ks8Var, Context context) {
        this.d = ks8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        ks8 ks8Var = this.d;
        if (i == ks8Var.x) {
            return 4;
        }
        if (i == ks8Var.n) {
            return 3;
        }
        if (i == ks8Var.f) {
            return 2;
        }
        if (i != ks8Var.h && i != ks8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        String M0;
        String M02;
        ks8 ks8Var = this.d;
        boolean z = ks8Var.E;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        li5 li5Var = (li5) view;
                        if (i == ks8Var.n) {
                            if (z) {
                                li5Var.setText(ue6.G(ks8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                li5Var.setText(ue6.M0(2131746561, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                om6 om6Var = (om6) view;
                om6Var.a(zsb.v6, zsb.u6);
                if (z) {
                    om6Var.b(2131232107, 5, ue6.M0(2131753677, null), false);
                    return;
                } else {
                    ue6.M0(2131746589, null);
                    throw null;
                }
            }
            iqb iqbVar = (iqb) view;
            if (i == ks8Var.h) {
                if (z) {
                    iqbVar.setFixedSize(0);
                    iqbVar.setText(ue6.M0(2131753662, null));
                    return;
                }
                iqbVar.setFixedSize(8);
                iqbVar.setText(null);
                return;
            } else if (i == ks8Var.w) {
                iqbVar.setFixedSize(12);
                iqbVar.setText("");
                return;
            } else {
                return;
            }
        }
        rm6 rm6Var = (rm6) view;
        if (z) {
            long keyAt = ks8Var.getMessagesController().x0.keyAt(i - ks8Var.r);
            rm6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = ks8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ue6.M0(2131753141, null).substring(0, 1).toUpperCase() + ue6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = ksb.l(new StringBuilder("+"), X1.phone, lb8.f());
                        } else {
                            M02 = ue6.M0(2131747551, null);
                        }
                    }
                    if (i != ks8Var.s - 1) {
                        z2 = true;
                    }
                    rm6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = ks8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ue6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ue6.M0(2131748388, null);
                } else if (!ae2.t0(M03)) {
                    M0 = ue6.M0(2131748387, null);
                } else {
                    M0 = ue6.M0(2131748384, null);
                }
                if (i != ks8Var.s - 1) {
                    z2 = true;
                }
                rm6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        li5 li5Var;
        FrameLayout iqbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        li5 li5Var2 = new li5(this.c, zsb.L6, 21, 11, false, null);
                        li5Var2.setHeight(43);
                        li5Var = li5Var2;
                    } else {
                        spb spbVar = new spb(viewGroup.getContext());
                        spbVar.k(ue6.M0(2131747634, null), false);
                        spbVar.g(-1, zsb.p7);
                        li5Var = spbVar;
                    }
                } else {
                    iqbVar = new om6(context);
                }
            } else {
                iqbVar = new iqb(context);
            }
            li5Var = iqbVar;
        } else {
            rm6 rm6Var = new rm6(this.c, 7, 6, true, null);
            rm6Var.setDelegate(new a38(this, (byte) 17));
            li5Var = rm6Var;
        }
        return new vc9(li5Var);
    }
}
