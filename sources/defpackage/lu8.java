package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class lu8 extends sd9 {
    public final Context c;
    public final mu8 d;

    public lu8(mu8 mu8Var, Context context) {
        this.d = mu8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        mu8 mu8Var = this.d;
        if (i == mu8Var.x) {
            return 4;
        }
        if (i == mu8Var.n) {
            return 3;
        }
        if (i == mu8Var.f) {
            return 2;
        }
        if (i != mu8Var.h && i != mu8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String M0;
        String M02;
        mu8 mu8Var = this.d;
        boolean z = mu8Var.E;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        pj5 pj5Var = (pj5) view;
                        if (i == mu8Var.n) {
                            if (z) {
                                pj5Var.setText(ag6.G(mu8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                pj5Var.setText(ag6.M0(2131746516, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                tn6 tn6Var = (tn6) view;
                tn6Var.a(lvb.v6, lvb.u6);
                if (z) {
                    tn6Var.b(2131232107, 5, ag6.M0(2131753677, null), false);
                    return;
                } else {
                    ag6.M0(2131746544, null);
                    throw null;
                }
            }
            tsb tsbVar = (tsb) view;
            if (i == mu8Var.h) {
                if (z) {
                    tsbVar.setFixedSize(0);
                    tsbVar.setText(ag6.M0(2131753662, null));
                    return;
                }
                tsbVar.setFixedSize(8);
                tsbVar.setText(null);
                return;
            } else if (i == mu8Var.w) {
                tsbVar.setFixedSize(12);
                tsbVar.setText("");
                return;
            } else {
                return;
            }
        }
        wn6 wn6Var = (wn6) view;
        if (z) {
            long keyAt = mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r);
            wn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = mu8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = ag6.M0(2131753141, null).substring(0, 1).toUpperCase() + ag6.M0(2131753141, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = wub.l(new StringBuilder("+"), X1.phone, nd8.g());
                        } else {
                            M02 = ag6.M0(2131747506, null);
                        }
                    }
                    if (i != mu8Var.s - 1) {
                        z2 = true;
                    }
                    wn6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = mu8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = ag6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = ag6.M0(2131748385, null);
                } else if (!ne2.t0(M03)) {
                    M0 = ag6.M0(2131748384, null);
                } else {
                    M0 = ag6.M0(2131748381, null);
                }
                if (i != mu8Var.s - 1) {
                    z2 = true;
                }
                wn6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        pj5 pj5Var;
        FrameLayout tsbVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        pj5 pj5Var2 = new pj5(this.c, lvb.L6, 21, 11, false, null);
                        pj5Var2.setHeight(43);
                        pj5Var = pj5Var2;
                    } else {
                        dsb dsbVar = new dsb(viewGroup.getContext());
                        dsbVar.k(ag6.M0(2131747589, null), false);
                        dsbVar.g(-1, lvb.p7);
                        pj5Var = dsbVar;
                    }
                } else {
                    tsbVar = new tn6(context);
                }
            } else {
                tsbVar = new tsb(context);
            }
            pj5Var = tsbVar;
        } else {
            wn6 wn6Var = new wn6(this.c, 7, 6, true, null);
            wn6Var.setDelegate(new r58(this, (byte) 16));
            pj5Var = wn6Var;
        }
        return new ue9(pj5Var);
    }
}
