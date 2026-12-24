package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class hy8 extends ai9 {
    public final Context c;
    public final iy8 d;

    public hy8(iy8 iy8Var, Context context) {
        this.d = iy8Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        iy8 iy8Var = this.d;
        if (i == iy8Var.x) {
            return 4;
        }
        if (i == iy8Var.n) {
            return 3;
        }
        if (i == iy8Var.f) {
            return 2;
        }
        if (i != iy8Var.h && i != iy8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        String M0;
        String M02;
        iy8 iy8Var = this.d;
        boolean z = iy8Var.E;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        jm5 jm5Var = (jm5) view;
                        if (i == iy8Var.n) {
                            if (z) {
                                jm5Var.setText(wi6.G(iy8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                jm5Var.setText(wi6.M0(2131746434, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                uq6 uq6Var = (uq6) view;
                uq6Var.a(p0c.p6, p0c.o6);
                if (z) {
                    uq6Var.b(2131232113, 5, wi6.M0(2131753678, null), false);
                    return;
                } else {
                    wi6.M0(2131746462, null);
                    throw null;
                }
            }
            wxb wxbVar = (wxb) view;
            if (i == iy8Var.h) {
                if (z) {
                    wxbVar.setFixedSize(0);
                    wxbVar.setText(wi6.M0(2131753663, null));
                    return;
                }
                wxbVar.setFixedSize(8);
                wxbVar.setText(null);
                return;
            } else if (i == iy8Var.w) {
                wxbVar.setFixedSize(12);
                wxbVar.setText("");
                return;
            } else {
                return;
            }
        }
        xq6 xq6Var = (xq6) view;
        if (z) {
            long keyAt = iy8Var.getMessagesController().z0.keyAt(i - iy8Var.r);
            xq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User Z1 = iy8Var.getMessagesController().Z1(Long.valueOf(keyAt));
                if (Z1 != null) {
                    if (Z1.bot) {
                        M02 = wi6.M0(2131753143, null).substring(0, 1).toUpperCase() + wi6.M0(2131753143, null).substring(1);
                    } else {
                        String str = Z1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = m0c.k(new StringBuilder("+"), Z1.phone, mh8.g());
                        } else {
                            M02 = wi6.M0(2131747425, null);
                        }
                    }
                    if (i != iy8Var.s - 1) {
                        z2 = true;
                    }
                    xq6Var.c(Z1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = iy8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = wi6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = wi6.M0(2131748311, null);
                } else if (!bf2.t0(M03)) {
                    M0 = wi6.M0(2131748310, null);
                } else {
                    M0 = wi6.M0(2131748307, null);
                }
                if (i != iy8Var.s - 1) {
                    z2 = true;
                }
                xq6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        jm5 jm5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        jm5 jm5Var2 = new jm5(this.c, p0c.F6, 21, 11, false, null);
                        jm5Var2.setHeight(43);
                        jm5Var = jm5Var2;
                    } else {
                        gxb gxbVar = new gxb(viewGroup.getContext());
                        gxbVar.k(wi6.M0(2131747508, null), false);
                        gxbVar.g(-1, p0c.j7);
                        jm5Var = gxbVar;
                    }
                } else {
                    jm5Var = new uq6(context, null);
                }
            } else {
                jm5Var = new wxb(context);
            }
        } else {
            xq6 xq6Var = new xq6(7, 6, null, this.c, true);
            xq6Var.setDelegate(new e78(this, (byte) 19));
            jm5Var = xq6Var;
        }
        return new cj9(jm5Var);
    }
}
