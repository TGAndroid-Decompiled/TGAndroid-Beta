package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vp5 extends tn9 {
    public final Context c;
    public final zp5 d;

    public vp5(zp5 zp5Var, Context context) {
        this.d = zp5Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        View view = vo9Var.a;
        if (!(view instanceof ww6) || !this.d.Y1.contains(Long.valueOf(((ww6) view).getUserId()))) {
            int i = vo9Var.f;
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
        zp5 zp5Var = this.d;
        if (i < zp5Var.d2 || i >= zp5Var.e2) {
            if (i < zp5Var.g2 || i >= zp5Var.h2) {
                if (i == zp5Var.b2) {
                    return 1;
                }
                if (i != zp5Var.i2 && i != zp5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == zp5Var.c2) {
                        return 4;
                    }
                    if (i == zp5Var.j2) {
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
    public final void t(vo9 vo9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        zp5 zp5Var = this.d;
        ArrayList arrayList = zp5Var.Q1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    rh5 rh5Var = (rh5) view;
                    if (i == zp5Var.i2) {
                        rh5Var.setText(uo6.M0(2131752265, null));
                        return;
                    } else if (i == zp5Var.f2) {
                        if (zp5Var.a2) {
                            rh5Var.setText(uo6.M0(2131742171, null));
                            return;
                        } else {
                            rh5Var.setText(uo6.M0(2131749098, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            sw6 sw6Var = (sw6) view;
            if (i == zp5Var.b2) {
                if ((!zp5Var.V1 || zp5Var.W1) && zp5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                sw6Var.b(2131232218, 7, uo6.M0(2131742835, null), z);
                return;
            }
            return;
        }
        ww6 ww6Var = (ww6) view;
        ww6Var.setTag(Integer.valueOf(i));
        int i4 = zp5Var.d2;
        if (i >= i4 && i < zp5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = zp5Var.g2;
            if (i >= i5 && i < zp5Var.h2) {
                tLObject = (TLObject) zp5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < zp5Var.d2 || i >= (i2 = zp5Var.e2)) {
            i2 = zp5Var.h2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User b2 = cq7.w1(zp5Var.a).b2(Long.valueOf(j));
        if (b2 != null) {
            ww6Var.setCustomImageVisible(zp5Var.Y1.contains(Long.valueOf(b2.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ww6Var.c(b2, null, null, z);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ww6Var = new View(context);
                        } else {
                            ?? nt4Var = new nt4(context, null);
                            nt4Var.setViewType(6);
                            nt4Var.setIsSingleCell(true);
                            nt4Var.e(d7c.Og, d7c.Ah, d7c.Sg);
                            ww6Var = nt4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                        ww6Var = view;
                    }
                } else {
                    ?? rh5Var = new rh5(context, null);
                    f8c.h(d7c.Sg, null, rh5Var);
                    rh5Var.setTextColor(d7c.zh);
                    ww6Var = rh5Var;
                }
            } else {
                ?? sw6Var = new sw6(context, null);
                int i2 = d7c.Yg;
                sw6Var.a(i2, i2);
                sw6Var.setDividerColor(d7c.Pg);
                ww6Var = sw6Var;
            }
        } else {
            ww6 ww6Var2 = new ww6(6, 2, null, this.c, false);
            ww6Var2.setCustomRightImage(2131232207);
            ww6Var2.setNameColor(d7c.v0(null, d7c.Wg, false));
            int v0 = d7c.v0(null, d7c.Ug, false);
            int v02 = d7c.v0(null, d7c.Yg, false);
            ww6Var2.S = true;
            ww6Var2.L = v0;
            ww6Var2.M = v02;
            ww6Var2.setDividerColor(d7c.Pg);
            ww6Var = ww6Var2;
        }
        return new vo9(ww6Var);
    }
}
