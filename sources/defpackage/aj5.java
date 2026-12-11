package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aj5 extends xe9 {
    public final Context c;
    public final ej5 d;

    public aj5(ej5 ej5Var, Context context) {
        this.d = ej5Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        View view = zf9Var.a;
        if (!(view instanceof ip6) || !this.d.V1.contains(Long.valueOf(((ip6) view).getUserId()))) {
            int i = zf9Var.f;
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
        ej5 ej5Var = this.d;
        if (i < ej5Var.a2 || i >= ej5Var.b2) {
            if (i < ej5Var.d2 || i >= ej5Var.e2) {
                if (i == ej5Var.Y1) {
                    return 1;
                }
                if (i != ej5Var.f2 && i != ej5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == ej5Var.Z1) {
                        return 4;
                    }
                    if (i == ej5Var.g2) {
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
    public final void t(zf9 zf9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        ej5 ej5Var = this.d;
        ArrayList arrayList = ej5Var.N1;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ab5 ab5Var = (ab5) view;
                    if (i == ej5Var.f2) {
                        ab5Var.setText(jh6.M0(2131752300, null));
                        return;
                    } else if (i == ej5Var.c2) {
                        if (ej5Var.X1) {
                            ab5Var.setText(jh6.M0(2131742302, null));
                            return;
                        } else {
                            ab5Var.setText(jh6.M0(2131749186, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            fp6 fp6Var = (fp6) view;
            if (i == ej5Var.Y1) {
                if ((!ej5Var.S1 || ej5Var.T1) && ej5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                fp6Var.b(2131232213, 7, jh6.M0(2131742961, null), z);
                return;
            }
            return;
        }
        ip6 ip6Var = (ip6) view;
        ip6Var.setTag(Integer.valueOf(i));
        int i4 = ej5Var.a2;
        if (i >= i4 && i < ej5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = ej5Var.d2;
            if (i >= i5 && i < ej5Var.e2) {
                tLObject = (TLObject) ej5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < ej5Var.a2 || i >= (i2 = ej5Var.b2)) {
            i2 = ej5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = ca7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = li7.s1(ej5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            ip6Var.setCustomImageVisible(ej5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ip6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ip6 ip6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ip6Var = new View(context);
                        } else {
                            ?? ao4Var = new ao4(context, null);
                            ao4Var.setViewType(6);
                            ao4Var.setIsSingleCell(true);
                            ao4Var.e(jwb.Ug, jwb.Gh, jwb.Yg);
                            ip6Var = ao4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new lf9(-1, am.M(56.0f)));
                        ip6Var = view;
                    }
                } else {
                    ?? ab5Var = new ab5(context, null);
                    hxb.h(jwb.Yg, null, ab5Var);
                    ab5Var.setTextColor(jwb.Fh);
                    ip6Var = ab5Var;
                }
            } else {
                ?? fp6Var = new fp6(context, null);
                int i2 = jwb.eh;
                fp6Var.a(i2, i2);
                fp6Var.setDividerColor(jwb.Vg);
                ip6Var = fp6Var;
            }
        } else {
            ip6 ip6Var2 = new ip6(this.c, 6, 2, false, null);
            ip6Var2.setCustomRightImage(2131232202);
            ip6Var2.setNameColor(jwb.x0(null, jwb.ch, false));
            int x0 = jwb.x0(null, jwb.ah, false);
            int x02 = jwb.x0(null, jwb.eh, false);
            ip6Var2.P = true;
            ip6Var2.I = x0;
            ip6Var2.J = x02;
            ip6Var2.setDividerColor(jwb.Vg);
            ip6Var = ip6Var2;
        }
        return new zf9(ip6Var);
    }
}
