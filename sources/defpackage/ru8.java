package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class ru8 extends be9 {
    public final Context c;
    public final su8 d;

    public ru8(su8 su8Var, Context context) {
        this.d = su8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        su8 su8Var = this.d;
        if (i == su8Var.x) {
            return 4;
        }
        if (i == su8Var.n) {
            return 3;
        }
        if (i == su8Var.f) {
            return 2;
        }
        if (i != su8Var.h && i != su8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String M0;
        String M02;
        su8 su8Var = this.d;
        boolean z = su8Var.E;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        vj5 vj5Var = (vj5) view;
                        if (i == su8Var.n) {
                            if (z) {
                                vj5Var.setText(fg6.G(su8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                vj5Var.setText(fg6.M0(2131746517, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                zn6 zn6Var = (zn6) view;
                zn6Var.a(svb.v6, svb.u6);
                if (z) {
                    zn6Var.b(2131232107, 5, fg6.M0(2131753677, null), false);
                    return;
                } else {
                    fg6.M0(2131746545, null);
                    throw null;
                }
            }
            atb atbVar = (atb) view;
            if (i == su8Var.h) {
                if (z) {
                    atbVar.setFixedSize(0);
                    atbVar.setText(fg6.M0(2131753662, null));
                    return;
                }
                atbVar.setFixedSize(8);
                atbVar.setText(null);
                return;
            } else if (i == su8Var.w) {
                atbVar.setFixedSize(12);
                atbVar.setText("");
                return;
            } else {
                return;
            }
        }
        co6 co6Var = (co6) view;
        if (z) {
            long keyAt = su8Var.getMessagesController().z0.keyAt(i - su8Var.r);
            co6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = su8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = fg6.M0(2131753142, null).substring(0, 1).toUpperCase() + fg6.M0(2131753142, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = pvb.k(new StringBuilder("+"), X1.phone, ud8.g());
                        } else {
                            M02 = fg6.M0(2131747507, null);
                        }
                    }
                    if (i != su8Var.s - 1) {
                        z2 = true;
                    }
                    co6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = su8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = fg6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = fg6.M0(2131748386, null);
                } else if (!se2.t0(M03)) {
                    M0 = fg6.M0(2131748385, null);
                } else {
                    M0 = fg6.M0(2131748382, null);
                }
                if (i != su8Var.s - 1) {
                    z2 = true;
                }
                co6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        vj5 vj5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        vj5 vj5Var2 = new vj5(this.c, svb.L6, 21, 11, false, null);
                        vj5Var2.setHeight(43);
                        vj5Var = vj5Var2;
                    } else {
                        ksb ksbVar = new ksb(viewGroup.getContext());
                        ksbVar.k(fg6.M0(2131747590, null), false);
                        ksbVar.g(-1, svb.p7);
                        vj5Var = ksbVar;
                    }
                } else {
                    vj5Var = new zn6(context, null);
                }
            } else {
                vj5Var = new atb(context);
            }
        } else {
            co6 co6Var = new co6(this.c, 7, 6, true, null);
            co6Var.setDelegate(new z58(this, (byte) 16));
            vj5Var = co6Var;
        }
        return new ef9(vj5Var);
    }
}
