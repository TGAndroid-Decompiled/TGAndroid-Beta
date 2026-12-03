package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jh5 extends lc9 {
    public final Context c;
    public final nh5 d;

    public jh5(nh5 nh5Var, Context context) {
        this.d = nh5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if (!(view instanceof mn6) || !this.d.V1.contains(Long.valueOf(((mn6) view).getUserId()))) {
            int i = pd9Var.f;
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
        nh5 nh5Var = this.d;
        if (i < nh5Var.a2 || i >= nh5Var.b2) {
            if (i < nh5Var.d2 || i >= nh5Var.e2) {
                if (i == nh5Var.Y1) {
                    return 1;
                }
                if (i != nh5Var.f2 && i != nh5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == nh5Var.Z1) {
                        return 4;
                    }
                    if (i == nh5Var.g2) {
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
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        nh5 nh5Var = this.d;
        ArrayList arrayList = nh5Var.N1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    i95 i95Var = (i95) view;
                    if (i == nh5Var.f2) {
                        i95Var.setText(qf6.M0(2131752298, null));
                        return;
                    } else if (i == nh5Var.c2) {
                        if (nh5Var.X1) {
                            i95Var.setText(qf6.M0(2131742367, null));
                            return;
                        } else {
                            i95Var.setText(qf6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            jn6 jn6Var = (jn6) view;
            if (i == nh5Var.Y1) {
                if ((!nh5Var.S1 || nh5Var.T1) && nh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                jn6Var.b(2131232211, 7, qf6.M0(2131743026, null), z);
                return;
            }
            return;
        }
        mn6 mn6Var = (mn6) view;
        mn6Var.setTag(Integer.valueOf(i));
        int i4 = nh5Var.a2;
        if (i >= i4 && i < nh5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = nh5Var.d2;
            if (i >= i5 && i < nh5Var.e2) {
                tLObject = (TLObject) nh5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < nh5Var.a2 || i >= (i2 = nh5Var.b2)) {
            i2 = nh5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = u87.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = ah7.s1(nh5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            mn6Var.setCustomImageVisible(nh5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            mn6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn6 mn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            mn6Var = new View(context);
                        } else {
                            ?? mn4Var = new mn4(context, null);
                            mn4Var.setViewType(6);
                            mn4Var.setIsSingleCell(true);
                            mn4Var.e(wtb.Wg, wtb.Ih, wtb.ah);
                            mn6Var = mn4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                        mn6Var = view;
                    }
                } else {
                    ?? i95Var = new i95(context, null);
                    uub.h(wtb.ah, null, i95Var);
                    i95Var.setTextColor(wtb.Hh);
                    mn6Var = i95Var;
                }
            } else {
                ?? jn6Var = new jn6(context);
                int i2 = wtb.gh;
                jn6Var.a(i2, i2);
                jn6Var.setDividerColor(wtb.Xg);
                mn6Var = jn6Var;
            }
        } else {
            mn6 mn6Var2 = new mn6(this.c, 6, 2, false, null);
            mn6Var2.setCustomRightImage(2131232200);
            mn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            mn6Var2.P = true;
            mn6Var2.I = w0;
            mn6Var2.J = w02;
            mn6Var2.setDividerColor(wtb.Xg);
            mn6Var = mn6Var2;
        }
        return new pd9(mn6Var);
    }
}
