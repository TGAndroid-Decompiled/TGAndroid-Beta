package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qf5 extends qa9 {
    public final Context c;
    public final uf5 d;

    public qf5(uf5 uf5Var, Context context) {
        this.d = uf5Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        View view = ub9Var.a;
        if (!(view instanceof ul6) || !this.d.Z1.contains(Long.valueOf(((ul6) view).getUserId()))) {
            int i = ub9Var.f;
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
        uf5 uf5Var = this.d;
        if (i < uf5Var.e2 || i >= uf5Var.f2) {
            if (i < uf5Var.h2 || i >= uf5Var.i2) {
                if (i == uf5Var.c2) {
                    return 1;
                }
                if (i != uf5Var.j2 && i != uf5Var.g2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == uf5Var.d2) {
                        return 4;
                    }
                    if (i == uf5Var.k2) {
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
    public final void t(ub9 ub9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        uf5 uf5Var = this.d;
        ArrayList arrayList = uf5Var.R1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    p75 p75Var = (p75) view;
                    if (i == uf5Var.j2) {
                        p75Var.setText(xd6.M0(2131752298, null));
                        return;
                    } else if (i == uf5Var.g2) {
                        if (uf5Var.b2) {
                            p75Var.setText(xd6.M0(2131742375, null));
                            return;
                        } else {
                            p75Var.setText(xd6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            rl6 rl6Var = (rl6) view;
            if (i == uf5Var.c2) {
                if ((!uf5Var.W1 || uf5Var.X1) && uf5Var.j2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                rl6Var.b(2131232211, 7, xd6.M0(2131743034, null), z);
                return;
            }
            return;
        }
        ul6 ul6Var = (ul6) view;
        ul6Var.setTag(Integer.valueOf(i));
        int i4 = uf5Var.e2;
        if (i >= i4 && i < uf5Var.f2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = uf5Var.h2;
            if (i >= i5 && i < uf5Var.i2) {
                tLObject = (TLObject) uf5Var.S1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < uf5Var.e2 || i >= (i2 = uf5Var.f2)) {
            i2 = uf5Var.i2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = a77.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = ef7.s1(uf5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            ul6Var.setCustomImageVisible(uf5Var.Z1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ul6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ul6Var = new View(context);
                        } else {
                            ?? ul4Var = new ul4(context, null);
                            ul4Var.setViewType(6);
                            ul4Var.setIsSingleCell(true);
                            ul4Var.e(xrb.Wg, xrb.Ih, xrb.ah);
                            ul6Var = ul4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                        ul6Var = view;
                    }
                } else {
                    ?? p75Var = new p75(context, null);
                    vsb.h(xrb.ah, null, p75Var);
                    p75Var.setTextColor(xrb.Hh);
                    ul6Var = p75Var;
                }
            } else {
                ?? rl6Var = new rl6(context);
                int i2 = xrb.gh;
                rl6Var.a(i2, i2);
                rl6Var.setDividerColor(xrb.Xg);
                ul6Var = rl6Var;
            }
        } else {
            ul6 ul6Var2 = new ul6(this.c, 6, 2, false, null);
            ul6Var2.setCustomRightImage(2131232200);
            ul6Var2.setNameColor(xrb.w0(null, xrb.eh, false));
            int w0 = xrb.w0(null, xrb.ch, false);
            int w02 = xrb.w0(null, xrb.gh, false);
            ul6Var2.P = true;
            ul6Var2.I = w0;
            ul6Var2.J = w02;
            ul6Var2.setDividerColor(xrb.Xg);
            ul6Var = ul6Var2;
        }
        return new ub9(ul6Var);
    }
}
