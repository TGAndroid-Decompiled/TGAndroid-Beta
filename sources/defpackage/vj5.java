package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vj5 extends zf9 {
    public final Context c;
    public final zj5 d;

    public vj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        View view = bh9Var.a;
        if (!(view instanceof cq6) || !this.d.V1.contains(Long.valueOf(((cq6) view).getUserId()))) {
            int i = bh9Var.f;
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
        zj5 zj5Var = this.d;
        if (i < zj5Var.a2 || i >= zj5Var.b2) {
            if (i < zj5Var.d2 || i >= zj5Var.e2) {
                if (i == zj5Var.Y1) {
                    return 1;
                }
                if (i != zj5Var.f2 && i != zj5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == zj5Var.Z1) {
                        return 4;
                    }
                    if (i == zj5Var.g2) {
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
    public final void t(bh9 bh9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        zj5 zj5Var = this.d;
        ArrayList arrayList = zj5Var.N1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    sb5 sb5Var = (sb5) view;
                    if (i == zj5Var.f2) {
                        sb5Var.setText(fi6.M0(2131752300, null));
                        return;
                    } else if (i == zj5Var.c2) {
                        if (zj5Var.X1) {
                            sb5Var.setText(fi6.M0(2131742282, null));
                            return;
                        } else {
                            sb5Var.setText(fi6.M0(2131749177, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            zp6 zp6Var = (zp6) view;
            if (i == zj5Var.Y1) {
                if ((!zj5Var.S1 || zj5Var.T1) && zj5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                zp6Var.b(2131232213, 7, fi6.M0(2131742944, null), z);
                return;
            }
            return;
        }
        cq6 cq6Var = (cq6) view;
        cq6Var.setTag(Integer.valueOf(i));
        int i4 = zj5Var.a2;
        if (i >= i4 && i < zj5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = zj5Var.d2;
            if (i >= i5 && i < zj5Var.e2) {
                tLObject = (TLObject) zj5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < zj5Var.a2 || i >= (i2 = zj5Var.b2)) {
            i2 = zj5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = xa7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = ij7.s1(zj5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            cq6Var.setCustomImageVisible(zj5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            cq6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        cq6 cq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            cq6Var = new View(context);
                        } else {
                            ?? oo4Var = new oo4(context, null);
                            oo4Var.setViewType(6);
                            oo4Var.setIsSingleCell(true);
                            oo4Var.e(vxb.Og, vxb.Ah, vxb.Sg);
                            cq6Var = oo4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                        cq6Var = view;
                    }
                } else {
                    ?? sb5Var = new sb5(context, null);
                    xyb.h(vxb.Sg, null, sb5Var);
                    sb5Var.setTextColor(vxb.zh);
                    cq6Var = sb5Var;
                }
            } else {
                ?? zp6Var = new zp6(context, null);
                int i2 = vxb.Yg;
                zp6Var.a(i2, i2);
                zp6Var.setDividerColor(vxb.Pg);
                cq6Var = zp6Var;
            }
        } else {
            cq6 cq6Var2 = new cq6(this.c, 6, 2, false, null);
            cq6Var2.setCustomRightImage(2131232202);
            cq6Var2.setNameColor(vxb.v0(null, vxb.Wg, false));
            int v0 = vxb.v0(null, vxb.Ug, false);
            int v02 = vxb.v0(null, vxb.Yg, false);
            cq6Var2.P = true;
            cq6Var2.I = v0;
            cq6Var2.J = v02;
            cq6Var2.setDividerColor(vxb.Pg);
            cq6Var = cq6Var2;
        }
        return new bh9(cq6Var);
    }
}
