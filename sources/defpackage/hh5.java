package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hh5 extends kc9 {
    public final Context c;
    public final lh5 d;

    public hh5(lh5 lh5Var, Context context) {
        this.d = lh5Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        View view = od9Var.a;
        if (!(view instanceof kn6) || !this.d.V1.contains(Long.valueOf(((kn6) view).getUserId()))) {
            int i = od9Var.f;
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
        lh5 lh5Var = this.d;
        if (i < lh5Var.a2 || i >= lh5Var.b2) {
            if (i < lh5Var.d2 || i >= lh5Var.e2) {
                if (i == lh5Var.Y1) {
                    return 1;
                }
                if (i != lh5Var.f2 && i != lh5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == lh5Var.Z1) {
                        return 4;
                    }
                    if (i == lh5Var.g2) {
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
    public final void t(od9 od9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        lh5 lh5Var = this.d;
        ArrayList arrayList = lh5Var.N1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    g95 g95Var = (g95) view;
                    if (i == lh5Var.f2) {
                        g95Var.setText(of6.M0(2131752298, null));
                        return;
                    } else if (i == lh5Var.c2) {
                        if (lh5Var.X1) {
                            g95Var.setText(of6.M0(2131742369, null));
                            return;
                        } else {
                            g95Var.setText(of6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            hn6 hn6Var = (hn6) view;
            if (i == lh5Var.Y1) {
                if ((!lh5Var.S1 || lh5Var.T1) && lh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                hn6Var.b(2131232211, 7, of6.M0(2131743028, null), z);
                return;
            }
            return;
        }
        kn6 kn6Var = (kn6) view;
        kn6Var.setTag(Integer.valueOf(i));
        int i4 = lh5Var.a2;
        if (i >= i4 && i < lh5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = lh5Var.d2;
            if (i >= i5 && i < lh5Var.e2) {
                tLObject = (TLObject) lh5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < lh5Var.a2 || i >= (i2 = lh5Var.b2)) {
            i2 = lh5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = s87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = yg7.s1(lh5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            kn6Var.setCustomImageVisible(lh5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            kn6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn6 kn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            kn6Var = new View(context);
                        } else {
                            ?? kn4Var = new kn4(context, null);
                            kn4Var.setViewType(6);
                            kn4Var.setIsSingleCell(true);
                            kn4Var.e(wtb.Wg, wtb.Ih, wtb.ah);
                            kn6Var = kn4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                        kn6Var = view;
                    }
                } else {
                    ?? g95Var = new g95(context, null);
                    uub.h(wtb.ah, null, g95Var);
                    g95Var.setTextColor(wtb.Hh);
                    kn6Var = g95Var;
                }
            } else {
                ?? hn6Var = new hn6(context);
                int i2 = wtb.gh;
                hn6Var.a(i2, i2);
                hn6Var.setDividerColor(wtb.Xg);
                kn6Var = hn6Var;
            }
        } else {
            kn6 kn6Var2 = new kn6(this.c, 6, 2, false, null);
            kn6Var2.setCustomRightImage(2131232200);
            kn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            kn6Var2.P = true;
            kn6Var2.I = w0;
            kn6Var2.J = w02;
            kn6Var2.setDividerColor(wtb.Xg);
            kn6Var = kn6Var2;
        }
        return new od9(kn6Var);
    }
}
