package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class sw8 extends fg9 {
    public final Context c;
    public final tw8 d;

    public sw8(tw8 tw8Var, Context context) {
        this.d = tw8Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        tw8 tw8Var = this.d;
        if (i == tw8Var.x) {
            return 4;
        }
        if (i == tw8Var.n) {
            return 3;
        }
        if (i == tw8Var.f) {
            return 2;
        }
        if (i != tw8Var.h && i != tw8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        String M0;
        String M02;
        tw8 tw8Var = this.d;
        boolean z = tw8Var.E;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        yl5 yl5Var = (yl5) view;
                        if (i == tw8Var.n) {
                            if (z) {
                                yl5Var.setText(ki6.G(tw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                yl5Var.setText(ki6.M0(2131746484, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                eq6 eq6Var = (eq6) view;
                eq6Var.a(gyb.p6, gyb.o6);
                if (z) {
                    eq6Var.b(2131232109, 5, ki6.M0(2131753678, null), false);
                    return;
                } else {
                    ki6.M0(2131746512, null);
                    throw null;
                }
            }
            qvb qvbVar = (qvb) view;
            if (i == tw8Var.h) {
                if (z) {
                    qvbVar.setFixedSize(0);
                    qvbVar.setText(ki6.M0(2131753663, null));
                    return;
                }
                qvbVar.setFixedSize(8);
                qvbVar.setText(null);
                return;
            } else if (i == tw8Var.w) {
                qvbVar.setFixedSize(12);
                qvbVar.setText("");
                return;
            } else {
                return;
            }
        }
        hq6 hq6Var = (hq6) view;
        if (z) {
            long keyAt = tw8Var.getMessagesController().z0.keyAt(i - tw8Var.r);
            hq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = tw8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ki6.M0(2131753143, null).substring(0, 1).toUpperCase() + ki6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = n4c.k(new StringBuilder("+"), X1.phone, yf8.g());
                        } else {
                            M02 = ki6.M0(2131747474, null);
                        }
                    }
                    if (i != tw8Var.s - 1) {
                        z2 = true;
                    }
                    hq6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = tw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ki6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ki6.M0(2131748360, null);
                } else if (!bf2.t0(M03)) {
                    M0 = ki6.M0(2131748359, null);
                } else {
                    M0 = ki6.M0(2131748356, null);
                }
                if (i != tw8Var.s - 1) {
                    z2 = true;
                }
                hq6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        yl5 yl5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        yl5 yl5Var2 = new yl5(this.c, gyb.F6, 21, 11, false, null);
                        yl5Var2.setHeight(43);
                        yl5Var = yl5Var2;
                    } else {
                        avb avbVar = new avb(viewGroup.getContext());
                        avbVar.k(ki6.M0(2131747557, null), false);
                        avbVar.g(-1, gyb.j7);
                        yl5Var = avbVar;
                    }
                } else {
                    yl5Var = new eq6(context, null);
                }
            } else {
                yl5Var = new qvb(context);
            }
        } else {
            hq6 hq6Var = new hq6(this.c, 7, 6, true, null);
            hq6Var.setDelegate(new a88(this, (byte) 16));
            yl5Var = hq6Var;
        }
        return new hh9(yl5Var);
    }
}
