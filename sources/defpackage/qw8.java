package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class qw8 extends dg9 {
    public final Context c;
    public final rw8 d;

    public qw8(rw8 rw8Var, Context context) {
        this.d = rw8Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        rw8 rw8Var = this.d;
        if (i == rw8Var.x) {
            return 4;
        }
        if (i == rw8Var.n) {
            return 3;
        }
        if (i == rw8Var.f) {
            return 2;
        }
        if (i != rw8Var.h && i != rw8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String M0;
        String M02;
        rw8 rw8Var = this.d;
        boolean z = rw8Var.E;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        wl5 wl5Var = (wl5) view;
                        if (i == rw8Var.n) {
                            if (z) {
                                wl5Var.setText(ii6.G(rw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                wl5Var.setText(ii6.M0(2131746484, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                cq6 cq6Var = (cq6) view;
                cq6Var.a(eyb.p6, eyb.o6);
                if (z) {
                    cq6Var.b(2131232109, 5, ii6.M0(2131753678, null), false);
                    return;
                } else {
                    ii6.M0(2131746512, null);
                    throw null;
                }
            }
            ovb ovbVar = (ovb) view;
            if (i == rw8Var.h) {
                if (z) {
                    ovbVar.setFixedSize(0);
                    ovbVar.setText(ii6.M0(2131753663, null));
                    return;
                }
                ovbVar.setFixedSize(8);
                ovbVar.setText(null);
                return;
            } else if (i == rw8Var.w) {
                ovbVar.setFixedSize(12);
                ovbVar.setText("");
                return;
            } else {
                return;
            }
        }
        fq6 fq6Var = (fq6) view;
        if (z) {
            long keyAt = rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r);
            fq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = rw8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ii6.M0(2131753143, null).substring(0, 1).toUpperCase() + ii6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = l4c.k(new StringBuilder("+"), X1.phone, wf8.g());
                        } else {
                            M02 = ii6.M0(2131747474, null);
                        }
                    }
                    if (i != rw8Var.s - 1) {
                        z2 = true;
                    }
                    fq6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = rw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ii6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ii6.M0(2131748360, null);
                } else if (!bf2.t0(M03)) {
                    M0 = ii6.M0(2131748359, null);
                } else {
                    M0 = ii6.M0(2131748356, null);
                }
                if (i != rw8Var.s - 1) {
                    z2 = true;
                }
                fq6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        wl5 wl5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        wl5 wl5Var2 = new wl5(this.c, eyb.F6, 21, 11, false, null);
                        wl5Var2.setHeight(43);
                        wl5Var = wl5Var2;
                    } else {
                        yub yubVar = new yub(viewGroup.getContext());
                        yubVar.k(ii6.M0(2131747557, null), false);
                        yubVar.g(-1, eyb.j7);
                        wl5Var = yubVar;
                    }
                } else {
                    wl5Var = new cq6(context, null);
                }
            } else {
                wl5Var = new ovb(context);
            }
        } else {
            fq6 fq6Var = new fq6(this.c, 7, 6, true, null);
            fq6Var.setDelegate(new y78(this, (byte) 16));
            wl5Var = fq6Var;
        }
        return new fh9(wl5Var);
    }
}
