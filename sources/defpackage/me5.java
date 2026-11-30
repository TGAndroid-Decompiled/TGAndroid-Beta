package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class me5 extends k99 {
    public final Context c;
    public final qe5 d;

    public me5(qe5 qe5Var, Context context) {
        this.d = qe5Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        View view = na9Var.a;
        if (!(view instanceof qk6) || !this.d.Z1.contains(Long.valueOf(((qk6) view).getUserId()))) {
            int i = na9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.l2;
    }

    @Override
    public final int d(int i) {
        qe5 qe5Var = this.d;
        if (i < qe5Var.e2 || i >= qe5Var.f2) {
            if (i < qe5Var.h2 || i >= qe5Var.i2) {
                if (i == qe5Var.c2) {
                    return 1;
                }
                if (i != qe5Var.j2 && i != qe5Var.g2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == qe5Var.d2) {
                        return 4;
                    }
                    if (i == qe5Var.k2) {
                        return 5;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        qe5 qe5Var = this.d;
        ArrayList arrayList = qe5Var.R1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    m65 m65Var = (m65) view;
                    if (i == qe5Var.j2) {
                        m65Var.setText(sc6.M0(2131752298, null));
                        return;
                    } else if (i == qe5Var.g2) {
                        if (qe5Var.b2) {
                            m65Var.setText(sc6.M0(2131742448, null));
                            return;
                        } else {
                            m65Var.setText(sc6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            nk6 nk6Var = (nk6) view;
            if (i == qe5Var.c2) {
                if ((!qe5Var.W1 || qe5Var.X1) && qe5Var.j2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                nk6Var.b(2131232211, 7, sc6.M0(2131743034, null), z);
                return;
            }
            return;
        }
        qk6 qk6Var = (qk6) view;
        qk6Var.setTag(Integer.valueOf(i));
        int i4 = qe5Var.e2;
        if (i >= i4 && i < qe5Var.f2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = qe5Var.h2;
            if (i >= i5 && i < qe5Var.i2) {
                tLObject = (TLObject) qe5Var.S1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < qe5Var.e2 || i >= (i2 = qe5Var.f2)) {
            i2 = qe5Var.i2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = y57.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = ce7.s1(qe5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            qk6Var.setCustomImageVisible(qe5Var.Z1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            qk6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        qk6 qk6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            qk6Var = new View(context);
                        } else {
                            ?? pl4Var = new pl4(context, null);
                            pl4Var.setViewType(6);
                            pl4Var.setIsSingleCell(true);
                            pl4Var.e(pqb.Wg, pqb.Ih, pqb.ah);
                            qk6Var = pl4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new z99(-1, gl.M(56.0f)));
                        qk6Var = view;
                    }
                } else {
                    ?? m65Var = new m65(context, null);
                    nrb.h(pqb.ah, null, m65Var);
                    m65Var.setTextColor(pqb.Hh);
                    qk6Var = m65Var;
                }
            } else {
                ?? nk6Var = new nk6(context);
                int i2 = pqb.gh;
                nk6Var.a(i2, i2);
                nk6Var.setDividerColor(pqb.Xg);
                qk6Var = nk6Var;
            }
        } else {
            qk6 qk6Var2 = new qk6(this.c, 6, 2, false, null);
            qk6Var2.setCustomRightImage(2131232200);
            qk6Var2.setNameColor(pqb.w0(null, pqb.eh, false));
            int w0 = pqb.w0(null, pqb.ch, false);
            int w02 = pqb.w0(null, pqb.gh, false);
            qk6Var2.P = true;
            qk6Var2.I = w0;
            qk6Var2.J = w02;
            qk6Var2.setDividerColor(pqb.Xg);
            qk6Var = qk6Var2;
        }
        return new na9(qk6Var);
    }
}
