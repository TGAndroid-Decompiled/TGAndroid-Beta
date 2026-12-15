package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class mw8 extends zf9 {
    public final Context c;
    public final nw8 d;

    public mw8(nw8 nw8Var, Context context) {
        this.d = nw8Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        nw8 nw8Var = this.d;
        if (i == nw8Var.x) {
            return 4;
        }
        if (i == nw8Var.n) {
            return 3;
        }
        if (i == nw8Var.f) {
            return 2;
        }
        if (i != nw8Var.h && i != nw8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String M0;
        String M02;
        nw8 nw8Var = this.d;
        boolean z = nw8Var.E;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        tl5 tl5Var = (tl5) view;
                        if (i == nw8Var.n) {
                            if (z) {
                                tl5Var.setText(fi6.G(nw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                tl5Var.setText(fi6.M0(2131746484, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                zp6 zp6Var = (zp6) view;
                zp6Var.a(vxb.p6, vxb.o6);
                if (z) {
                    zp6Var.b(2131232109, 5, fi6.M0(2131753678, null), false);
                    return;
                } else {
                    fi6.M0(2131746512, null);
                    throw null;
                }
            }
            fvb fvbVar = (fvb) view;
            if (i == nw8Var.h) {
                if (z) {
                    fvbVar.setFixedSize(0);
                    fvbVar.setText(fi6.M0(2131753663, null));
                    return;
                }
                fvbVar.setFixedSize(8);
                fvbVar.setText(null);
                return;
            } else if (i == nw8Var.w) {
                fvbVar.setFixedSize(12);
                fvbVar.setText("");
                return;
            } else {
                return;
            }
        }
        cq6 cq6Var = (cq6) view;
        if (z) {
            long keyAt = nw8Var.getMessagesController().z0.keyAt(i - nw8Var.r);
            cq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = nw8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = fi6.M0(2131753143, null).substring(0, 1).toUpperCase() + fi6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = c4c.k(new StringBuilder("+"), X1.phone, sf8.g());
                        } else {
                            M02 = fi6.M0(2131747474, null);
                        }
                    }
                    if (i != nw8Var.s - 1) {
                        z2 = true;
                    }
                    cq6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = nw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = fi6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = fi6.M0(2131748360, null);
                } else if (!bf2.t0(M03)) {
                    M0 = fi6.M0(2131748359, null);
                } else {
                    M0 = fi6.M0(2131748356, null);
                }
                if (i != nw8Var.s - 1) {
                    z2 = true;
                }
                cq6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        tl5 tl5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        tl5 tl5Var2 = new tl5(this.c, vxb.F6, 21, 11, false, null);
                        tl5Var2.setHeight(43);
                        tl5Var = tl5Var2;
                    } else {
                        pub pubVar = new pub(viewGroup.getContext());
                        pubVar.k(fi6.M0(2131747557, null), false);
                        pubVar.g(-1, vxb.j7);
                        tl5Var = pubVar;
                    }
                } else {
                    tl5Var = new zp6(context, null);
                }
            } else {
                tl5Var = new fvb(context);
            }
        } else {
            cq6 cq6Var = new cq6(this.c, 7, 6, true, null);
            cq6Var.setDelegate(new u78(this, (byte) 16));
            tl5Var = cq6Var;
        }
        return new bh9(tl5Var);
    }
}
