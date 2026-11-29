package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hf5 extends t99 {
    public final Context c;
    public final lf5 d;

    public hf5(lf5 lf5Var, Context context) {
        this.d = lf5Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        View view = xa9Var.a;
        if (!(view instanceof ll6) || !this.d.Z1.contains(Long.valueOf(((ll6) view).getUserId()))) {
            int i = xa9Var.f;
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
        lf5 lf5Var = this.d;
        if (i < lf5Var.e2 || i >= lf5Var.f2) {
            if (i < lf5Var.h2 || i >= lf5Var.i2) {
                if (i == lf5Var.c2) {
                    return 1;
                }
                if (i != lf5Var.j2 && i != lf5Var.g2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == lf5Var.d2) {
                        return 4;
                    }
                    if (i == lf5Var.k2) {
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
    public final void t(xa9 xa9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        lf5 lf5Var = this.d;
        ArrayList arrayList = lf5Var.R1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    h75 h75Var = (h75) view;
                    if (i == lf5Var.j2) {
                        h75Var.setText(nd6.M0(2131752274, null));
                        return;
                    } else if (i == lf5Var.g2) {
                        if (lf5Var.b2) {
                            h75Var.setText(nd6.M0(2131742424, null));
                            return;
                        } else {
                            h75Var.setText(nd6.M0(2131749178, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            il6 il6Var = (il6) view;
            if (i == lf5Var.c2) {
                if ((!lf5Var.W1 || lf5Var.X1) && lf5Var.j2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                il6Var.b(2131232209, 7, nd6.M0(2131743010, null), z);
                return;
            }
            return;
        }
        ll6 ll6Var = (ll6) view;
        ll6Var.setTag(Integer.valueOf(i));
        int i4 = lf5Var.e2;
        if (i >= i4 && i < lf5Var.f2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = lf5Var.h2;
            if (i >= i5 && i < lf5Var.i2) {
                tLObject = (TLObject) lf5Var.S1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < lf5Var.e2 || i >= (i2 = lf5Var.f2)) {
            i2 = lf5Var.i2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = s67.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User Y1 = ye7.t1(lf5Var.a).Y1(Long.valueOf(j));
        if (Y1 != null) {
            ll6Var.setCustomImageVisible(lf5Var.Z1.contains(Long.valueOf(Y1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ll6Var.c(Y1, null, null, z);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ll6 ll6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ll6Var = new View(context);
                        } else {
                            ?? xl4Var = new xl4(context, null);
                            xl4Var.setViewType(6);
                            xl4Var.setIsSingleCell(true);
                            xl4Var.e(brb.Wg, brb.Ih, brb.ah);
                            ll6Var = xl4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                        ll6Var = view;
                    }
                } else {
                    ?? h75Var = new h75(context, null);
                    asb.h(brb.ah, null, h75Var);
                    h75Var.setTextColor(brb.Hh);
                    ll6Var = h75Var;
                }
            } else {
                ?? il6Var = new il6(context);
                int i2 = brb.gh;
                il6Var.a(i2, i2);
                il6Var.setDividerColor(brb.Xg);
                ll6Var = il6Var;
            }
        } else {
            ll6 ll6Var2 = new ll6(this.c, 6, 2, false, null);
            ll6Var2.setCustomRightImage(2131232198);
            ll6Var2.setNameColor(brb.w0(null, brb.eh, false));
            int w0 = brb.w0(null, brb.ch, false);
            int w02 = brb.w0(null, brb.gh, false);
            ll6Var2.P = true;
            ll6Var2.I = w0;
            ll6Var2.J = w02;
            ll6Var2.setDividerColor(brb.Xg);
            ll6Var = ll6Var2;
        }
        return new xa9(ll6Var);
    }
}
