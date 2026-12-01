package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ms8 extends sb9 {
    public final Context c;
    public final ns8 d;

    public ms8(ns8 ns8Var, Context context) {
        this.d = ns8Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        ns8 ns8Var = this.d;
        if (i == ns8Var.x) {
            return 4;
        }
        if (i == ns8Var.n) {
            return 3;
        }
        if (i == ns8Var.f) {
            return 2;
        }
        if (i != ns8Var.h && i != ns8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        String M0;
        String M02;
        ns8 ns8Var = this.d;
        boolean z = ns8Var.E;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        mi5 mi5Var = (mi5) view;
                        if (i == ns8Var.n) {
                            if (z) {
                                mi5Var.setText(ve6.G(ns8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                mi5Var.setText(ve6.M0(2131746561, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                pm6 pm6Var = (pm6) view;
                pm6Var.a(ctb.v6, ctb.u6);
                if (z) {
                    pm6Var.b(2131232107, 5, ve6.M0(2131753677, null), false);
                    return;
                } else {
                    ve6.M0(2131746589, null);
                    throw null;
                }
            }
            lqb lqbVar = (lqb) view;
            if (i == ns8Var.h) {
                if (z) {
                    lqbVar.setFixedSize(0);
                    lqbVar.setText(ve6.M0(2131753662, null));
                    return;
                }
                lqbVar.setFixedSize(8);
                lqbVar.setText(null);
                return;
            } else if (i == ns8Var.w) {
                lqbVar.setFixedSize(12);
                lqbVar.setText("");
                return;
            } else {
                return;
            }
        }
        sm6 sm6Var = (sm6) view;
        if (z) {
            long keyAt = ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r);
            sm6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = ns8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ve6.M0(2131753141, null).substring(0, 1).toUpperCase() + ve6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = nsb.l(new StringBuilder("+"), X1.phone, ob8.f());
                        } else {
                            M02 = ve6.M0(2131747551, null);
                        }
                    }
                    if (i != ns8Var.s - 1) {
                        z2 = true;
                    }
                    sm6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = ns8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ve6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ve6.M0(2131748388, null);
                } else if (!ae2.t0(M03)) {
                    M0 = ve6.M0(2131748387, null);
                } else {
                    M0 = ve6.M0(2131748384, null);
                }
                if (i != ns8Var.s - 1) {
                    z2 = true;
                }
                sm6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        mi5 mi5Var;
        FrameLayout lqbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        mi5 mi5Var2 = new mi5(this.c, ctb.L6, 21, 11, false, null);
                        mi5Var2.setHeight(43);
                        mi5Var = mi5Var2;
                    } else {
                        vpb vpbVar = new vpb(viewGroup.getContext());
                        vpbVar.k(ve6.M0(2131747634, null), false);
                        vpbVar.g(-1, ctb.p7);
                        mi5Var = vpbVar;
                    }
                } else {
                    lqbVar = new pm6(context);
                }
            } else {
                lqbVar = new lqb(context);
            }
            mi5Var = lqbVar;
        } else {
            sm6 sm6Var = new sm6(this.c, 7, 6, true, null);
            sm6Var.setDelegate(new d38(this, (byte) 17));
            mi5Var = sm6Var;
        }
        return new yc9(mi5Var);
    }
}
