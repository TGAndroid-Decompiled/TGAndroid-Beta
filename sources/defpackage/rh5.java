package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rh5 extends sd9 {
    public final Context c;
    public final vh5 d;

    public rh5(vh5 vh5Var, Context context) {
        this.d = vh5Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        View view = ue9Var.a;
        if (!(view instanceof wn6) || !this.d.V1.contains(Long.valueOf(((wn6) view).getUserId()))) {
            int i = ue9Var.f;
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
        vh5 vh5Var = this.d;
        if (i < vh5Var.a2 || i >= vh5Var.b2) {
            if (i < vh5Var.d2 || i >= vh5Var.e2) {
                if (i == vh5Var.Y1) {
                    return 1;
                }
                if (i != vh5Var.f2 && i != vh5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == vh5Var.Z1) {
                        return 4;
                    }
                    if (i == vh5Var.g2) {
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
    public final void t(ue9 ue9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        vh5 vh5Var = this.d;
        ArrayList arrayList = vh5Var.N1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    q95 q95Var = (q95) view;
                    if (i == vh5Var.f2) {
                        q95Var.setText(ag6.M0(2131752298, null));
                        return;
                    } else if (i == vh5Var.c2) {
                        if (vh5Var.X1) {
                            q95Var.setText(ag6.M0(2131742324, null));
                            return;
                        } else {
                            q95Var.setText(ag6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            tn6 tn6Var = (tn6) view;
            if (i == vh5Var.Y1) {
                if ((!vh5Var.S1 || vh5Var.T1) && vh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                tn6Var.b(2131232211, 7, ag6.M0(2131742983, null), z);
                return;
            }
            return;
        }
        wn6 wn6Var = (wn6) view;
        wn6Var.setTag(Integer.valueOf(i));
        int i4 = vh5Var.a2;
        if (i >= i4 && i < vh5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = vh5Var.d2;
            if (i >= i5 && i < vh5Var.e2) {
                tLObject = (TLObject) vh5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < vh5Var.a2 || i >= (i2 = vh5Var.b2)) {
            i2 = vh5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = e97.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = kh7.s1(vh5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            wn6Var.setCustomImageVisible(vh5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            wn6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        wn6 wn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            wn6Var = new View(context);
                        } else {
                            ?? vn4Var = new vn4(context, null);
                            vn4Var.setViewType(6);
                            vn4Var.setIsSingleCell(true);
                            vn4Var.e(lvb.Wg, lvb.Ih, lvb.ah);
                            wn6Var = vn4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                        wn6Var = view;
                    }
                } else {
                    ?? q95Var = new q95(context, null);
                    jwb.h(lvb.ah, null, q95Var);
                    q95Var.setTextColor(lvb.Hh);
                    wn6Var = q95Var;
                }
            } else {
                ?? tn6Var = new tn6(context);
                int i2 = lvb.gh;
                tn6Var.a(i2, i2);
                tn6Var.setDividerColor(lvb.Xg);
                wn6Var = tn6Var;
            }
        } else {
            wn6 wn6Var2 = new wn6(this.c, 6, 2, false, null);
            wn6Var2.setCustomRightImage(2131232200);
            wn6Var2.setNameColor(lvb.w0(null, lvb.eh, false));
            int w0 = lvb.w0(null, lvb.ch, false);
            int w02 = lvb.w0(null, lvb.gh, false);
            wn6Var2.P = true;
            wn6Var2.I = w0;
            wn6Var2.J = w02;
            wn6Var2.setDividerColor(lvb.Xg);
            wn6Var = wn6Var2;
        }
        return new ue9(wn6Var);
    }
}
