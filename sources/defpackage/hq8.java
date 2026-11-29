package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class hq8 extends t99 {
    public final Context c;
    public final iq8 d;

    public hq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        iq8 iq8Var = this.d;
        if (i == iq8Var.x) {
            return 4;
        }
        if (i == iq8Var.n) {
            return 3;
        }
        if (i == iq8Var.f) {
            return 2;
        }
        if (i != iq8Var.h && i != iq8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String M0;
        String M02;
        iq8 iq8Var = this.d;
        boolean z = iq8Var.E;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        fh5 fh5Var = (fh5) view;
                        if (i == iq8Var.n) {
                            if (z) {
                                fh5Var.setText(nd6.G(iq8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                fh5Var.setText(nd6.M0(2131746537, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                il6 il6Var = (il6) view;
                il6Var.a(brb.v6, brb.u6);
                if (z) {
                    il6Var.b(2131232105, 5, nd6.M0(2131753653, null), false);
                    return;
                } else {
                    nd6.M0(2131746565, null);
                    throw null;
                }
            }
            job jobVar = (job) view;
            if (i == iq8Var.h) {
                if (z) {
                    jobVar.setFixedSize(0);
                    jobVar.setText(nd6.M0(2131753638, null));
                    return;
                }
                jobVar.setFixedSize(8);
                jobVar.setText(null);
                return;
            } else if (i == iq8Var.w) {
                jobVar.setFixedSize(12);
                jobVar.setText("");
                return;
            } else {
                return;
            }
        }
        ll6 ll6Var = (ll6) view;
        if (z) {
            long keyAt = iq8Var.getMessagesController().x0.keyAt(i - iq8Var.r);
            ll6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User Y1 = iq8Var.getMessagesController().Y1(Long.valueOf(keyAt));
                if (Y1 != null) {
                    if (Y1.bot) {
                        M02 = nd6.M0(2131753117, null).substring(0, 1).toUpperCase() + nd6.M0(2131753117, null).substring(1);
                    } else {
                        String str = Y1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = yqb.k(new StringBuilder("+"), Y1.phone, o98.f());
                        } else {
                            M02 = nd6.M0(2131747527, null);
                        }
                    }
                    if (i != iq8Var.s - 1) {
                        z2 = true;
                    }
                    ll6Var.c(Y1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat N0 = iq8Var.getMessagesController().N0(Long.valueOf(-keyAt));
            if (N0 != null) {
                int i3 = N0.participants_count;
                if (i3 != 0) {
                    M0 = nd6.G(i3, "Members", new Object[0]);
                } else if (N0.has_geo) {
                    M0 = nd6.M0(2131748364, null);
                } else if (!de2.t0(N0)) {
                    M0 = nd6.M0(2131748363, null);
                } else {
                    M0 = nd6.M0(2131748360, null);
                }
                if (i != iq8Var.s - 1) {
                    z2 = true;
                }
                ll6Var.c(N0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        fh5 fh5Var;
        FrameLayout jobVar;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        fh5 fh5Var2 = new fh5(this.c, brb.L6, 21, 11, false, null);
                        fh5Var2.setHeight(43);
                        fh5Var = fh5Var2;
                    } else {
                        tnb tnbVar = new tnb(viewGroup.getContext());
                        tnbVar.k(nd6.M0(2131747610, null), false);
                        tnbVar.g(-1, brb.p7);
                        fh5Var = tnbVar;
                    }
                } else {
                    jobVar = new il6(context);
                }
            } else {
                jobVar = new job(context);
            }
            fh5Var = jobVar;
        } else {
            ll6 ll6Var = new ll6(this.c, 7, 6, true, null);
            ll6Var.setDelegate(new ez7(this, (byte) 19));
            fh5Var = ll6Var;
        }
        return new xa9(fh5Var);
    }
}
