package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class t49 extends no9 {
    public final Context c;
    public final u49 d;

    public t49(u49 u49Var, Context context) {
        this.d = u49Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        u49 u49Var = this.d;
        if (i == u49Var.x) {
            return 4;
        }
        if (i == u49Var.n) {
            return 3;
        }
        if (i == u49Var.f) {
            return 2;
        }
        if (i != u49Var.h && i != u49Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String M0;
        String M02;
        u49 u49Var = this.d;
        boolean z = u49Var.H;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        or5 or5Var = (or5) view;
                        if (i == u49Var.n) {
                            if (z) {
                                or5Var.setText(qo6.G(u49Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                or5Var.setText(qo6.M0(2131746406, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                ow6 ow6Var = (ow6) view;
                ow6Var.a(ord.p6, ord.o6);
                if (z) {
                    ow6Var.b(2131232114, 5, qo6.M0(2131753646, null), false);
                    return;
                } else {
                    qo6.M0(2131746434, null);
                    throw null;
                }
            }
            xod xodVar = (xod) view;
            if (i == u49Var.h) {
                if (z) {
                    xodVar.setFixedSize(0);
                    xodVar.setText(qo6.M0(2131753631, null));
                    return;
                }
                xodVar.setFixedSize(8);
                xodVar.setText(null);
                return;
            } else if (i == u49Var.w) {
                xodVar.setFixedSize(12);
                xodVar.setText("");
                return;
            } else {
                return;
            }
        }
        sw6 sw6Var = (sw6) view;
        if (z) {
            long keyAt = u49Var.getMessagesController().C0.keyAt(i - u49Var.r);
            sw6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User b2 = u49Var.getMessagesController().b2(Long.valueOf(keyAt));
                if (b2 != null) {
                    if (b2.bot) {
                        M02 = qo6.M0(2131753111, null).substring(0, 1).toUpperCase() + qo6.M0(2131753111, null).substring(1);
                    } else {
                        String str = b2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = ayb.k(new StringBuilder("+"), b2.phone, wn8.g());
                        } else {
                            M02 = qo6.M0(2131747397, null);
                        }
                    }
                    if (i != u49Var.s - 1) {
                        z2 = true;
                    }
                    sw6Var.c(b2, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat O0 = u49Var.getMessagesController().O0(Long.valueOf(-keyAt));
            if (O0 != null) {
                int i3 = O0.participants_count;
                if (i3 != 0) {
                    M0 = qo6.G(i3, "Members", new Object[0]);
                } else if (O0.has_geo) {
                    M0 = qo6.M0(2131748281, null);
                } else if (!yg2.t0(O0)) {
                    M0 = qo6.M0(2131748280, null);
                } else {
                    M0 = qo6.M0(2131748277, null);
                }
                if (i != u49Var.s - 1) {
                    z2 = true;
                }
                sw6Var.c(O0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        or5 or5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        or5 or5Var2 = new or5(this.c, ord.F6, 21, 11, false, null);
                        or5Var2.setHeight(43);
                        or5Var = or5Var2;
                    } else {
                        hod hodVar = new hod(viewGroup.getContext());
                        hodVar.k(qo6.M0(2131747480, null), false);
                        hodVar.g(-1, ord.j7);
                        or5Var = hodVar;
                    }
                } else {
                    or5Var = new ow6(context, null);
                }
            } else {
                or5Var = new xod(context);
            }
        } else {
            sw6 sw6Var = new sw6(7, 6, null, this.c, true);
            sw6Var.setDelegate(new ha8(this, (byte) 22));
            or5Var = sw6Var;
        }
        return new pp9(or5Var);
    }
}
