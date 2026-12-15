package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ak5 extends fg9 {
    public final Context c;
    public final ek5 d;

    public ak5(ek5 ek5Var, Context context) {
        this.d = ek5Var;
        this.c = context;
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        View view = hh9Var.a;
        if (!(view instanceof hq6) || !this.d.V1.contains(Long.valueOf(((hq6) view).getUserId()))) {
            int i = hh9Var.f;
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
        ek5 ek5Var = this.d;
        if (i < ek5Var.a2 || i >= ek5Var.b2) {
            if (i < ek5Var.d2 || i >= ek5Var.e2) {
                if (i == ek5Var.Y1) {
                    return 1;
                }
                if (i != ek5Var.f2 && i != ek5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == ek5Var.Z1) {
                        return 4;
                    }
                    if (i == ek5Var.g2) {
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
    public final void t(hh9 hh9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        ek5 ek5Var = this.d;
        ArrayList arrayList = ek5Var.N1;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    yb5 yb5Var = (yb5) view;
                    if (i == ek5Var.f2) {
                        yb5Var.setText(ki6.M0(2131752300, null));
                        return;
                    } else if (i == ek5Var.c2) {
                        if (ek5Var.X1) {
                            yb5Var.setText(ki6.M0(2131742282, null));
                            return;
                        } else {
                            yb5Var.setText(ki6.M0(2131749177, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            eq6 eq6Var = (eq6) view;
            if (i == ek5Var.Y1) {
                if ((!ek5Var.S1 || ek5Var.T1) && ek5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                eq6Var.b(2131232213, 7, ki6.M0(2131742944, null), z);
                return;
            }
            return;
        }
        hq6 hq6Var = (hq6) view;
        hq6Var.setTag(Integer.valueOf(i));
        int i4 = ek5Var.a2;
        if (i >= i4 && i < ek5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = ek5Var.d2;
            if (i >= i5 && i < ek5Var.e2) {
                tLObject = (TLObject) ek5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < ek5Var.a2 || i >= (i2 = ek5Var.b2)) {
            i2 = ek5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = db7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = oj7.s1(ek5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            hq6Var.setCustomImageVisible(ek5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            hq6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        hq6 hq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            hq6Var = new View(context);
                        } else {
                            ?? ro4Var = new ro4(context, null);
                            ro4Var.setViewType(6);
                            ro4Var.setIsSingleCell(true);
                            ro4Var.e(gyb.Og, gyb.Ah, gyb.Sg);
                            hq6Var = ro4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                        hq6Var = view;
                    }
                } else {
                    ?? yb5Var = new yb5(context, null);
                    izb.h(gyb.Sg, null, yb5Var);
                    yb5Var.setTextColor(gyb.zh);
                    hq6Var = yb5Var;
                }
            } else {
                ?? eq6Var = new eq6(context, null);
                int i2 = gyb.Yg;
                eq6Var.a(i2, i2);
                eq6Var.setDividerColor(gyb.Pg);
                hq6Var = eq6Var;
            }
        } else {
            hq6 hq6Var2 = new hq6(this.c, 6, 2, false, null);
            hq6Var2.setCustomRightImage(2131232202);
            hq6Var2.setNameColor(gyb.v0(null, gyb.Wg, false));
            int v0 = gyb.v0(null, gyb.Ug, false);
            int v02 = gyb.v0(null, gyb.Yg, false);
            hq6Var2.P = true;
            hq6Var2.I = v0;
            hq6Var2.J = v02;
            hq6Var2.setDividerColor(gyb.Pg);
            hq6Var = hq6Var2;
        }
        return new hh9(hq6Var);
    }
}
