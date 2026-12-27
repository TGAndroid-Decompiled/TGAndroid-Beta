package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qp5 extends no9 {
    public final Context c;
    public final up5 d;

    public qp5(up5 up5Var, Context context) {
        this.d = up5Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        View view = pp9Var.a;
        if (!(view instanceof sw6) || !this.d.Y1.contains(Long.valueOf(((sw6) view).getUserId()))) {
            int i = pp9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.k2;
    }

    @Override
    public final int d(int i) {
        up5 up5Var = this.d;
        if (i < up5Var.d2 || i >= up5Var.e2) {
            if (i < up5Var.g2 || i >= up5Var.h2) {
                if (i == up5Var.b2) {
                    return 1;
                }
                if (i != up5Var.i2 && i != up5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == up5Var.c2) {
                        return 4;
                    }
                    if (i == up5Var.j2) {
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
    public final void t(pp9 pp9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        up5 up5Var = this.d;
        ArrayList arrayList = up5Var.Q1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    mh5 mh5Var = (mh5) view;
                    if (i == up5Var.i2) {
                        mh5Var.setText(qo6.M0(2131752265, null));
                        return;
                    } else if (i == up5Var.f2) {
                        if (up5Var.a2) {
                            mh5Var.setText(qo6.M0(2131742171, null));
                            return;
                        } else {
                            mh5Var.setText(qo6.M0(2131749098, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            ow6 ow6Var = (ow6) view;
            if (i == up5Var.b2) {
                if ((!up5Var.V1 || up5Var.W1) && up5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                ow6Var.b(2131232218, 7, qo6.M0(2131742835, null), z);
                return;
            }
            return;
        }
        sw6 sw6Var = (sw6) view;
        sw6Var.setTag(Integer.valueOf(i));
        int i4 = up5Var.d2;
        if (i >= i4 && i < up5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = up5Var.g2;
            if (i >= i5 && i < up5Var.h2) {
                tLObject = (TLObject) up5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < up5Var.d2 || i >= (i2 = up5Var.e2)) {
            i2 = up5Var.h2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User b2 = kq7.w1(up5Var.a).b2(Long.valueOf(j));
        if (b2 != null) {
            sw6Var.setCustomImageVisible(up5Var.Y1.contains(Long.valueOf(b2.id)));
            if (i != i2 - 1) {
                z = true;
            }
            sw6Var.c(b2, null, null, z);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            sw6Var = new View(context);
                        } else {
                            ?? it4Var = new it4(context, null);
                            it4Var.setViewType(6);
                            it4Var.setIsSingleCell(true);
                            it4Var.e(ord.Og, ord.Ah, ord.Sg);
                            sw6Var = it4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                        sw6Var = view;
                    }
                } else {
                    ?? mh5Var = new mh5(context, null);
                    qsd.h(ord.Sg, null, mh5Var);
                    mh5Var.setTextColor(ord.zh);
                    sw6Var = mh5Var;
                }
            } else {
                ?? ow6Var = new ow6(context, null);
                int i2 = ord.Yg;
                ow6Var.a(i2, i2);
                ow6Var.setDividerColor(ord.Pg);
                sw6Var = ow6Var;
            }
        } else {
            sw6 sw6Var2 = new sw6(6, 2, null, this.c, false);
            sw6Var2.setCustomRightImage(2131232207);
            sw6Var2.setNameColor(ord.v0(null, ord.Wg, false));
            int v0 = ord.v0(null, ord.Ug, false);
            int v02 = ord.v0(null, ord.Yg, false);
            sw6Var2.S = true;
            sw6Var2.L = v0;
            sw6Var2.M = v02;
            sw6Var2.setDividerColor(ord.Pg);
            sw6Var = sw6Var2;
        }
        return new pp9(sw6Var);
    }
}
