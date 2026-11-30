package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class aq8 extends k99 {
    public final Context c;
    public final bq8 d;

    public aq8(bq8 bq8Var, Context context) {
        this.d = bq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        bq8 bq8Var = this.d;
        if (i == bq8Var.x) {
            return 4;
        }
        if (i == bq8Var.n) {
            return 3;
        }
        if (i == bq8Var.f) {
            return 2;
        }
        if (i != bq8Var.h && i != bq8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String M0;
        String M02;
        bq8 bq8Var = this.d;
        boolean z = bq8Var.E;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        kg5 kg5Var = (kg5) view;
                        if (i == bq8Var.n) {
                            if (z) {
                                kg5Var.setText(sc6.G(bq8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                kg5Var.setText(sc6.M0(2131746561, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                nk6 nk6Var = (nk6) view;
                nk6Var.a(pqb.v6, pqb.u6);
                if (z) {
                    nk6Var.b(2131232107, 5, sc6.M0(2131753677, null), false);
                    return;
                } else {
                    sc6.M0(2131746589, null);
                    throw null;
                }
            }
            xnb xnbVar = (xnb) view;
            if (i == bq8Var.h) {
                if (z) {
                    xnbVar.setFixedSize(0);
                    xnbVar.setText(sc6.M0(2131753662, null));
                    return;
                }
                xnbVar.setFixedSize(8);
                xnbVar.setText(null);
                return;
            } else if (i == bq8Var.w) {
                xnbVar.setFixedSize(12);
                xnbVar.setText("");
                return;
            } else {
                return;
            }
        }
        qk6 qk6Var = (qk6) view;
        if (z) {
            long keyAt = bq8Var.getMessagesController().x0.keyAt(i - bq8Var.r);
            qk6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = bq8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = sc6.M0(2131753141, null).substring(0, 1).toUpperCase() + sc6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = mqb.k(new StringBuilder("+"), X1.phone, d98.f());
                        } else {
                            M02 = sc6.M0(2131747551, null);
                        }
                    }
                    if (i != bq8Var.s - 1) {
                        z2 = true;
                    }
                    qk6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = bq8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = sc6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = sc6.M0(2131748388, null);
                } else if (!fd2.t0(M03)) {
                    M0 = sc6.M0(2131748387, null);
                } else {
                    M0 = sc6.M0(2131748384, null);
                }
                if (i != bq8Var.s - 1) {
                    z2 = true;
                }
                qk6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kg5 kg5Var;
        FrameLayout xnbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        kg5 kg5Var2 = new kg5(this.c, pqb.L6, 21, 11, false, null);
                        kg5Var2.setHeight(43);
                        kg5Var = kg5Var2;
                    } else {
                        hnb hnbVar = new hnb(viewGroup.getContext());
                        hnbVar.k(sc6.M0(2131747634, null), false);
                        hnbVar.g(-1, pqb.p7);
                        kg5Var = hnbVar;
                    }
                } else {
                    xnbVar = new nk6(context);
                }
            } else {
                xnbVar = new xnb(context);
            }
            kg5Var = xnbVar;
        } else {
            qk6 qk6Var = new qk6(this.c, 7, 6, true, null);
            qk6Var.setDelegate(new t08(this, (byte) 17));
            kg5Var = qk6Var;
        }
        return new na9(kg5Var);
    }
}
