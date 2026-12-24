package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lk5 extends ai9 {
    public final Context c;
    public final pk5 d;

    public lk5(pk5 pk5Var, Context context) {
        this.d = pk5Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        View view = cj9Var.a;
        if (!(view instanceof xq6) || !this.d.V1.contains(Long.valueOf(((xq6) view).getUserId()))) {
            int i = cj9Var.f;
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
        pk5 pk5Var = this.d;
        if (i < pk5Var.a2 || i >= pk5Var.b2) {
            if (i < pk5Var.d2 || i >= pk5Var.e2) {
                if (i == pk5Var.Y1) {
                    return 1;
                }
                if (i != pk5Var.f2 && i != pk5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == pk5Var.Z1) {
                        return 4;
                    }
                    if (i == pk5Var.g2) {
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
    public final void t(cj9 cj9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        pk5 pk5Var = this.d;
        ArrayList arrayList = pk5Var.N1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ec5 ec5Var = (ec5) view;
                    if (i == pk5Var.f2) {
                        ec5Var.setText(wi6.M0(2131752297, null));
                        return;
                    } else if (i == pk5Var.c2) {
                        if (pk5Var.X1) {
                            ec5Var.setText(wi6.M0(2131742199, null));
                            return;
                        } else {
                            ec5Var.setText(wi6.M0(2131749128, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            uq6 uq6Var = (uq6) view;
            if (i == pk5Var.Y1) {
                if ((!pk5Var.S1 || pk5Var.T1) && pk5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                uq6Var.b(2131232217, 7, wi6.M0(2131742863, null), z);
                return;
            }
            return;
        }
        xq6 xq6Var = (xq6) view;
        xq6Var.setTag(Integer.valueOf(i));
        int i4 = pk5Var.a2;
        if (i >= i4 && i < pk5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = pk5Var.d2;
            if (i >= i5 && i < pk5Var.e2) {
                tLObject = (TLObject) pk5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < pk5Var.a2 || i >= (i2 = pk5Var.b2)) {
            i2 = pk5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User Z1 = pk7.u1(pk5Var.a).Z1(Long.valueOf(j));
        if (Z1 != null) {
            xq6Var.setCustomImageVisible(pk5Var.V1.contains(Long.valueOf(Z1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            xq6Var.c(Z1, null, null, z);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        xq6 xq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            xq6Var = new View(context);
                        } else {
                            ?? po4Var = new po4(context, null);
                            po4Var.setViewType(6);
                            po4Var.setIsSingleCell(true);
                            po4Var.e(p0c.Og, p0c.Ah, p0c.Sg);
                            xq6Var = po4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                        xq6Var = view;
                    }
                } else {
                    ?? ec5Var = new ec5(context, null);
                    r1c.h(p0c.Sg, null, ec5Var);
                    ec5Var.setTextColor(p0c.zh);
                    xq6Var = ec5Var;
                }
            } else {
                ?? uq6Var = new uq6(context, null);
                int i2 = p0c.Yg;
                uq6Var.a(i2, i2);
                uq6Var.setDividerColor(p0c.Pg);
                xq6Var = uq6Var;
            }
        } else {
            xq6 xq6Var2 = new xq6(6, 2, null, this.c, false);
            xq6Var2.setCustomRightImage(2131232206);
            xq6Var2.setNameColor(p0c.v0(null, p0c.Wg, false));
            int v0 = p0c.v0(null, p0c.Ug, false);
            int v02 = p0c.v0(null, p0c.Yg, false);
            xq6Var2.P = true;
            xq6Var2.I = v0;
            xq6Var2.J = v02;
            xq6Var2.setDividerColor(p0c.Pg);
            xq6Var = xq6Var2;
        }
        return new cj9(xq6Var);
    }
}
