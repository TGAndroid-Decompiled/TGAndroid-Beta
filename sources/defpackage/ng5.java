package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ng5 extends pb9 {
    public final Context c;
    public final rg5 d;

    public ng5(rg5 rg5Var, Context context) {
        this.d = rg5Var;
        this.c = context;
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        View view = vc9Var.a;
        if (!(view instanceof rm6) || !this.d.V1.contains(Long.valueOf(((rm6) view).getUserId()))) {
            int i = vc9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.h2;
    }

    @Override
    public final int d(int i) {
        rg5 rg5Var = this.d;
        if (i < rg5Var.a2 || i >= rg5Var.b2) {
            if (i < rg5Var.d2 || i >= rg5Var.e2) {
                if (i == rg5Var.Y1) {
                    return 1;
                }
                if (i != rg5Var.f2 && i != rg5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == rg5Var.Z1) {
                        return 4;
                    }
                    if (i == rg5Var.g2) {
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
    public final void t(vc9 vc9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        rg5 rg5Var = this.d;
        ArrayList arrayList = rg5Var.N1;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    m85 m85Var = (m85) view;
                    if (i == rg5Var.f2) {
                        m85Var.setText(ue6.M0(2131752298, null));
                        return;
                    } else if (i == rg5Var.c2) {
                        if (rg5Var.X1) {
                            m85Var.setText(ue6.M0(2131742375, null));
                            return;
                        } else {
                            m85Var.setText(ue6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            om6 om6Var = (om6) view;
            if (i == rg5Var.Y1) {
                if ((!rg5Var.S1 || rg5Var.T1) && rg5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                om6Var.b(2131232211, 7, ue6.M0(2131743034, null), z);
                return;
            }
            return;
        }
        rm6 rm6Var = (rm6) view;
        rm6Var.setTag(Integer.valueOf(i));
        int i4 = rg5Var.a2;
        if (i >= i4 && i < rg5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = rg5Var.d2;
            if (i >= i5 && i < rg5Var.e2) {
                tLObject = (TLObject) rg5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < rg5Var.a2 || i >= (i2 = rg5Var.b2)) {
            i2 = rg5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = z77.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = fg7.s1(rg5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            rm6Var.setCustomImageVisible(rg5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            rm6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        rm6 rm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            rm6Var = new View(context);
                        } else {
                            ?? rm4Var = new rm4(context, null);
                            rm4Var.setViewType(6);
                            rm4Var.setIsSingleCell(true);
                            rm4Var.e(zsb.Wg, zsb.Ih, zsb.ah);
                            rm6Var = rm4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new hc9(-1, gl.M(56.0f)));
                        rm6Var = view;
                    }
                } else {
                    ?? m85Var = new m85(context, null);
                    xtb.h(zsb.ah, null, m85Var);
                    m85Var.setTextColor(zsb.Hh);
                    rm6Var = m85Var;
                }
            } else {
                ?? om6Var = new om6(context);
                int i2 = zsb.gh;
                om6Var.a(i2, i2);
                om6Var.setDividerColor(zsb.Xg);
                rm6Var = om6Var;
            }
        } else {
            rm6 rm6Var2 = new rm6(this.c, 6, 2, false, null);
            rm6Var2.setCustomRightImage(2131232200);
            rm6Var2.setNameColor(zsb.w0(null, zsb.eh, false));
            int w0 = zsb.w0(null, zsb.ch, false);
            int w02 = zsb.w0(null, zsb.gh, false);
            rm6Var2.P = true;
            rm6Var2.I = w0;
            rm6Var2.J = w02;
            rm6Var2.setDividerColor(zsb.Xg);
            rm6Var = rm6Var2;
        }
        return new vc9(rm6Var);
    }
}
