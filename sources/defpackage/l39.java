package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class l39 extends an9 {
    public final Context c;
    public final m39 d;

    public l39(m39 m39Var, Context context) {
        this.d = m39Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        m39 m39Var = this.d;
        if (i == m39Var.x) {
            return 4;
        }
        if (i == m39Var.n) {
            return 3;
        }
        if (i == m39Var.f) {
            return 2;
        }
        if (i != m39Var.h && i != m39Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String M0;
        String M02;
        m39 m39Var = this.d;
        boolean z = m39Var.H;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        qq5 qq5Var = (qq5) view;
                        if (i == m39Var.n) {
                            if (z) {
                                qq5Var.setText(on6.G(m39Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                qq5Var.setText(on6.M0(2131746448, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                lv6 lv6Var = (lv6) view;
                lv6Var.a(j6c.p6, j6c.o6);
                if (z) {
                    lv6Var.b(2131232113, 5, on6.M0(2131753678, null), false);
                    return;
                } else {
                    on6.M0(2131746476, null);
                    throw null;
                }
            }
            r3c r3cVar = (r3c) view;
            if (i == m39Var.h) {
                if (z) {
                    r3cVar.setFixedSize(0);
                    r3cVar.setText(on6.M0(2131753663, null));
                    return;
                }
                r3cVar.setFixedSize(8);
                r3cVar.setText(null);
                return;
            } else if (i == m39Var.w) {
                r3cVar.setFixedSize(12);
                r3cVar.setText("");
                return;
            } else {
                return;
            }
        }
        ov6 ov6Var = (ov6) view;
        if (z) {
            long keyAt = m39Var.getMessagesController().C0.keyAt(i - m39Var.r);
            ov6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = m39Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = on6.M0(2131753143, null).substring(0, 1).toUpperCase() + on6.M0(2131753143, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = cyb.i(new StringBuilder("+"), X1.phone, om8.g());
                        } else {
                            M02 = on6.M0(2131747438, null);
                        }
                    }
                    if (i != m39Var.s - 1) {
                        z2 = true;
                    }
                    ov6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = m39Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = on6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = on6.M0(2131748324, null);
                } else if (!dg2.t0(M03)) {
                    M0 = on6.M0(2131748323, null);
                } else {
                    M0 = on6.M0(2131748320, null);
                }
                if (i != m39Var.s - 1) {
                    z2 = true;
                }
                ov6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        qq5 qq5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        qq5 qq5Var2 = new qq5(this.c, j6c.F6, 21, 11, false, null);
                        qq5Var2.setHeight(43);
                        qq5Var = qq5Var2;
                    } else {
                        b3c b3cVar = new b3c(viewGroup.getContext());
                        b3cVar.k(on6.M0(2131747521, null), false);
                        b3cVar.g(-1, j6c.j7);
                        qq5Var = b3cVar;
                    }
                } else {
                    qq5Var = new lv6(context, null);
                }
            } else {
                qq5Var = new r3c(context);
            }
        } else {
            ov6 ov6Var = new ov6(this.c, 7, 6, true, null);
            ov6Var.setDelegate(new td8(this, (byte) 18));
            qq5Var = ov6Var;
        }
        return new co9(qq5Var);
    }
}
