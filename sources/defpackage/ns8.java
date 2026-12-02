package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ns8 extends tb9 {
    public final Context c;
    public final os8 d;

    public ns8(os8 os8Var, Context context) {
        this.d = os8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        os8 os8Var = this.d;
        if (i == os8Var.x) {
            return 4;
        }
        if (i == os8Var.n) {
            return 3;
        }
        if (i == os8Var.f) {
            return 2;
        }
        if (i != os8Var.h && i != os8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        String M0;
        String M02;
        os8 os8Var = this.d;
        boolean z = os8Var.E;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        li5 li5Var = (li5) view;
                        if (i == os8Var.n) {
                            if (z) {
                                li5Var.setText(ue6.G(os8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                li5Var.setText(ue6.M0(2131746556, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                om6 om6Var = (om6) view;
                om6Var.a(etb.v6, etb.u6);
                if (z) {
                    om6Var.b(2131232107, 5, ue6.M0(2131753677, null), false);
                    return;
                } else {
                    ue6.M0(2131746584, null);
                    throw null;
                }
            }
            nqb nqbVar = (nqb) view;
            if (i == os8Var.h) {
                if (z) {
                    nqbVar.setFixedSize(0);
                    nqbVar.setText(ue6.M0(2131753662, null));
                    return;
                }
                nqbVar.setFixedSize(8);
                nqbVar.setText(null);
                return;
            } else if (i == os8Var.w) {
                nqbVar.setFixedSize(12);
                nqbVar.setText("");
                return;
            } else {
                return;
            }
        }
        rm6 rm6Var = (rm6) view;
        if (z) {
            long keyAt = os8Var.getMessagesController().x0.keyAt(i - os8Var.r);
            rm6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = os8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ue6.M0(2131753141, null).substring(0, 1).toUpperCase() + ue6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = psb.l(new StringBuilder("+"), X1.phone, pb8.f());
                        } else {
                            M02 = ue6.M0(2131747546, null);
                        }
                    }
                    if (i != os8Var.s - 1) {
                        z2 = true;
                    }
                    rm6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = os8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ue6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ue6.M0(2131748385, null);
                } else if (!ae2.t0(M03)) {
                    M0 = ue6.M0(2131748384, null);
                } else {
                    M0 = ue6.M0(2131748381, null);
                }
                if (i != os8Var.s - 1) {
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
    public final zc9 x(ViewGroup viewGroup, int i) {
        li5 li5Var;
        FrameLayout nqbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        li5 li5Var2 = new li5(this.c, etb.L6, 21, 11, false, null);
                        li5Var2.setHeight(43);
                        li5Var = li5Var2;
                    } else {
                        xpb xpbVar = new xpb(viewGroup.getContext());
                        xpbVar.k(ue6.M0(2131747629, null), false);
                        xpbVar.g(-1, etb.p7);
                        li5Var = xpbVar;
                    }
                } else {
                    nqbVar = new om6(context);
                }
            } else {
                nqbVar = new nqb(context);
            }
            li5Var = nqbVar;
        } else {
            rm6 rm6Var = new rm6(this.c, 7, 6, true, null);
            rm6Var.setDelegate(new s38(this, (byte) 16));
            li5Var = rm6Var;
        }
        return new zc9(li5Var);
    }
}
