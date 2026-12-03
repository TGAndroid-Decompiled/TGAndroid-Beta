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
                        hj5 hj5Var = (hj5) view;
                        if (i == dt8Var.n) {
                            if (z) {
                                hj5Var.setText(qf6.G(dt8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                hj5Var.setText(qf6.M0(2131746556, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                jn6 jn6Var = (jn6) view;
                jn6Var.a(wtb.v6, wtb.u6);
                if (z) {
                    jn6Var.b(2131232107, 5, qf6.M0(2131753677, null), false);
                    return;
                } else {
                    qf6.M0(2131746584, null);
                    throw null;
                }
            }
            grb grbVar = (grb) view;
            if (i == dt8Var.h) {
                if (z) {
                    grbVar.setFixedSize(0);
                    grbVar.setText(qf6.M0(2131753662, null));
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
        mn6 mn6Var = (mn6) view;
        if (z) {
            long keyAt = dt8Var.getMessagesController().z0.keyAt(i - dt8Var.r);
            mn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = dt8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = qf6.M0(2131753141, null).substring(0, 1).toUpperCase() + qf6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = zzb.k(new StringBuilder("+"), X1.phone, fc8.g());
                        } else {
                            M02 = qf6.M0(2131747546, null);
                        }
                    }
                    if (i != dt8Var.s - 1) {
                        z2 = true;
                    }
                    mn6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = dt8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = qf6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = qf6.M0(2131748385, null);
                } else if (!oe2.t0(M03)) {
                    M0 = qf6.M0(2131748384, null);
                } else {
                    M0 = qf6.M0(2131748381, null);
                }
                if (i != dt8Var.s - 1) {
                    z2 = true;
                }
                mn6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        hj5 hj5Var;
        FrameLayout grbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        hj5 hj5Var2 = new hj5(this.c, wtb.L6, 21, 11, false, null);
                        hj5Var2.setHeight(43);
                        hj5Var = hj5Var2;
                    } else {
                        qqb qqbVar = new qqb(viewGroup.getContext());
                        qqbVar.k(qf6.M0(2131747629, null), false);
                        qqbVar.g(-1, wtb.p7);
                        hj5Var = qqbVar;
                    }
                } else {
                    grbVar = new jn6(context);
                }
            } else {
                grbVar = new grb(context);
            }
            hj5Var = grbVar;
        } else {
            mn6 mn6Var = new mn6(this.c, 7, 6, true, null);
            mn6Var.setDelegate(new i48(this, (byte) 16));
            hj5Var = mn6Var;
        }
        return new pd9(hj5Var);
    }
}
