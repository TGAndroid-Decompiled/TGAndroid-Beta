package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class bt8 extends kc9 {
    public final Context c;
    public final ct8 d;

    public bt8(ct8 ct8Var, Context context) {
        this.d = ct8Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        ct8 ct8Var = this.d;
        if (i == ct8Var.x) {
            return 4;
        }
        if (i == ct8Var.n) {
            return 3;
        }
        if (i == ct8Var.f) {
            return 2;
        }
        if (i != ct8Var.h && i != ct8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String M0;
        String M02;
        ct8 ct8Var = this.d;
        boolean z = ct8Var.E;
        int i2 = od9Var.f;
        View view = od9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        fj5 fj5Var = (fj5) view;
                        if (i == ct8Var.n) {
                            if (z) {
                                fj5Var.setText(of6.G(ct8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                fj5Var.setText(of6.M0(2131746556, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                hn6 hn6Var = (hn6) view;
                hn6Var.a(wtb.v6, wtb.u6);
                if (z) {
                    hn6Var.b(2131232107, 5, of6.M0(2131753677, null), false);
                    return;
                } else {
                    of6.M0(2131746584, null);
                    throw null;
                }
            }
            frb frbVar = (frb) view;
            if (i == ct8Var.h) {
                if (z) {
                    frbVar.setFixedSize(0);
                    frbVar.setText(of6.M0(2131753662, null));
                    return;
                }
                frbVar.setFixedSize(8);
                frbVar.setText(null);
                return;
            } else if (i == ct8Var.w) {
                frbVar.setFixedSize(12);
                frbVar.setText("");
                return;
            } else {
                return;
            }
        }
        kn6 kn6Var = (kn6) view;
        if (z) {
            long keyAt = ct8Var.getMessagesController().x0.keyAt(i - ct8Var.r);
            kn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = ct8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = of6.M0(2131753141, null).substring(0, 1).toUpperCase() + of6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = ttb.k(new StringBuilder("+"), X1.phone, ec8.g());
                        } else {
                            M02 = of6.M0(2131747546, null);
                        }
                    }
                    if (i != ct8Var.s - 1) {
                        z2 = true;
                    }
                    kn6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = ct8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = of6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = of6.M0(2131748385, null);
                } else if (!ne2.t0(M03)) {
                    M0 = of6.M0(2131748384, null);
                } else {
                    M0 = of6.M0(2131748381, null);
                }
                if (i != ct8Var.s - 1) {
                    z2 = true;
                }
                kn6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        fj5 fj5Var;
        FrameLayout frbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        fj5 fj5Var2 = new fj5(this.c, wtb.L6, 21, 11, false, null);
                        fj5Var2.setHeight(43);
                        fj5Var = fj5Var2;
                    } else {
                        pqb pqbVar = new pqb(viewGroup.getContext());
                        pqbVar.k(of6.M0(2131747629, null), false);
                        pqbVar.g(-1, wtb.p7);
                        fj5Var = pqbVar;
                    }
                } else {
                    frbVar = new hn6(context);
                }
            } else {
                frbVar = new frb(context);
            }
            fj5Var = frbVar;
        } else {
            kn6 kn6Var = new kn6(this.c, 7, 6, true, null);
            kn6Var.setDelegate(new h48(this, (byte) 16));
            fj5Var = kn6Var;
        }
        return new od9(fj5Var);
    }
}
