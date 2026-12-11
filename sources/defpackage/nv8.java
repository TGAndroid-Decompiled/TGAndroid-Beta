package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class nv8 extends xe9 {
    public final Context c;
    public final ov8 d;

    public nv8(ov8 ov8Var, Context context) {
        this.d = ov8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        ov8 ov8Var = this.d;
        if (i == ov8Var.x) {
            return 4;
        }
        if (i == ov8Var.n) {
            return 3;
        }
        if (i == ov8Var.f) {
            return 2;
        }
        if (i != ov8Var.h && i != ov8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String M0;
        String M02;
        ov8 ov8Var = this.d;
        boolean z = ov8Var.E;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        yk5 yk5Var = (yk5) view;
                        if (i == ov8Var.n) {
                            if (z) {
                                yk5Var.setText(jh6.G(ov8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                yk5Var.setText(jh6.M0(2131746500, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                fp6 fp6Var = (fp6) view;
                fp6Var.a(jwb.v6, jwb.u6);
                if (z) {
                    fp6Var.b(2131232109, 5, jh6.M0(2131753678, null), false);
                    return;
                } else {
                    jh6.M0(2131746528, null);
                    throw null;
                }
            }
            rtb rtbVar = (rtb) view;
            if (i == ov8Var.h) {
                if (z) {
                    rtbVar.setFixedSize(0);
                    rtbVar.setText(jh6.M0(2131753663, null));
                    return;
                }
                rtbVar.setFixedSize(8);
                rtbVar.setText(null);
                return;
            } else if (i == ov8Var.w) {
                rtbVar.setFixedSize(12);
                rtbVar.setText("");
                return;
            } else {
                return;
            }
        }
        ip6 ip6Var = (ip6) view;
        if (z) {
            long keyAt = ov8Var.getMessagesController().z0.keyAt(i - ov8Var.r);
            ip6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = ov8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = jh6.M0(2131753143, null).substring(0, 1).toUpperCase() + jh6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = gwb.k(new StringBuilder("+"), X1.phone, qe8.g());
                        } else {
                            M02 = jh6.M0(2131747490, null);
                        }
                    }
                    if (i != ov8Var.s - 1) {
                        z2 = true;
                    }
                    ip6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = ov8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = jh6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = jh6.M0(2131748369, null);
                } else if (!ve2.t0(M03)) {
                    M0 = jh6.M0(2131748368, null);
                } else {
                    M0 = jh6.M0(2131748365, null);
                }
                if (i != ov8Var.s - 1) {
                    z2 = true;
                }
                ip6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        yk5 yk5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        yk5 yk5Var2 = new yk5(this.c, jwb.L6, 21, 11, false, null);
                        yk5Var2.setHeight(43);
                        yk5Var = yk5Var2;
                    } else {
                        btb btbVar = new btb(viewGroup.getContext());
                        btbVar.k(jh6.M0(2131747573, null), false);
                        btbVar.g(-1, jwb.p7);
                        yk5Var = btbVar;
                    }
                } else {
                    yk5Var = new fp6(context, null);
                }
            } else {
                yk5Var = new rtb(context);
            }
        } else {
            ip6 ip6Var = new ip6(this.c, 7, 6, true, null);
            ip6Var.setDelegate(new e68(this, (byte) 17));
            yk5Var = ip6Var;
        }
        return new zf9(yk5Var);
    }
}
