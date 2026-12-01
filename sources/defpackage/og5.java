package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class og5 extends sb9 {
    public final Context c;
    public final sg5 d;

    public og5(sg5 sg5Var, Context context) {
        this.d = sg5Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        View view = yc9Var.a;
        if (!(view instanceof sm6) || !this.d.V1.contains(Long.valueOf(((sm6) view).getUserId()))) {
            int i = yc9Var.f;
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
        sg5 sg5Var = this.d;
        if (i < sg5Var.a2 || i >= sg5Var.b2) {
            if (i < sg5Var.d2 || i >= sg5Var.e2) {
                if (i == sg5Var.Y1) {
                    return 1;
                }
                if (i != sg5Var.f2 && i != sg5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == sg5Var.Z1) {
                        return 4;
                    }
                    if (i == sg5Var.g2) {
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
    public final void t(yc9 yc9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        sg5 sg5Var = this.d;
        ArrayList arrayList = sg5Var.N1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    n85 n85Var = (n85) view;
                    if (i == sg5Var.f2) {
                        n85Var.setText(ve6.M0(2131752298, null));
                        return;
                    } else if (i == sg5Var.c2) {
                        if (sg5Var.X1) {
                            n85Var.setText(ve6.M0(2131742375, null));
                            return;
                        } else {
                            n85Var.setText(ve6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            pm6 pm6Var = (pm6) view;
            if (i == sg5Var.Y1) {
                if ((!sg5Var.S1 || sg5Var.T1) && sg5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                pm6Var.b(2131232211, 7, ve6.M0(2131743034, null), z);
                return;
            }
            return;
        }
        sm6 sm6Var = (sm6) view;
        sm6Var.setTag(Integer.valueOf(i));
        int i4 = sg5Var.a2;
        if (i >= i4 && i < sg5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = sg5Var.d2;
            if (i >= i5 && i < sg5Var.e2) {
                tLObject = (TLObject) sg5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < sg5Var.a2 || i >= (i2 = sg5Var.b2)) {
            i2 = sg5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = a87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = fg7.s1(sg5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            sm6Var.setCustomImageVisible(sg5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            sm6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm6 sm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            sm6Var = new View(context);
                        } else {
                            ?? sm4Var = new sm4(context, null);
                            sm4Var.setViewType(6);
                            sm4Var.setIsSingleCell(true);
                            sm4Var.e(ctb.Wg, ctb.Ih, ctb.ah);
                            sm6Var = sm4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                        sm6Var = view;
                    }
                } else {
                    ?? n85Var = new n85(context, null);
                    aub.h(ctb.ah, null, n85Var);
                    n85Var.setTextColor(ctb.Hh);
                    sm6Var = n85Var;
                }
            } else {
                ?? pm6Var = new pm6(context);
                int i2 = ctb.gh;
                pm6Var.a(i2, i2);
                pm6Var.setDividerColor(ctb.Xg);
                sm6Var = pm6Var;
            }
        } else {
            sm6 sm6Var2 = new sm6(this.c, 6, 2, false, null);
            sm6Var2.setCustomRightImage(2131232200);
            sm6Var2.setNameColor(ctb.w0(null, ctb.eh, false));
            int w0 = ctb.w0(null, ctb.ch, false);
            int w02 = ctb.w0(null, ctb.gh, false);
            sm6Var2.P = true;
            sm6Var2.I = w0;
            sm6Var2.J = w02;
            sm6Var2.setDividerColor(ctb.Xg);
            sm6Var = sm6Var2;
        }
        return new yc9(sm6Var);
    }
}
