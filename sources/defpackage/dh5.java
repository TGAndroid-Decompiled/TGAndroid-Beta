package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dh5 extends qb9 {
    public final Context c;
    public final gh5 d;

    public dh5(gh5 gh5Var, Context context) {
        this.d = gh5Var;
        this.c = context;
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        View view = rc9Var.a;
        if (!(view instanceof nn6) || !this.d.Y1.contains(Long.valueOf(((nn6) view).getUserId()))) {
            int i = rc9Var.f;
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
        gh5 gh5Var = this.d;
        if (i < gh5Var.d2 || i >= gh5Var.e2) {
            if (i < gh5Var.g2 || i >= gh5Var.h2) {
                if (i == gh5Var.b2) {
                    return 1;
                }
                if (i != gh5Var.i2 && i != gh5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == gh5Var.c2) {
                        return 4;
                    }
                    if (i == gh5Var.j2) {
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
    public final void t(rc9 rc9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        gh5 gh5Var = this.d;
        ArrayList arrayList = gh5Var.Q1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    qa5 qa5Var = (qa5) view;
                    if (i == gh5Var.i2) {
                        qa5Var.setText(rf6.M0(2131752265, null));
                        return;
                    } else if (i == gh5Var.f2) {
                        if (gh5Var.a2) {
                            qa5Var.setText(rf6.M0(2131742134, null));
                            return;
                        } else {
                            qa5Var.setText(rf6.M0(2131749098, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            kn6 kn6Var = (kn6) view;
            if (i == gh5Var.b2) {
                if ((!gh5Var.V1 || gh5Var.W1) && gh5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                kn6Var.b(2131232218, 7, rf6.M0(2131742798, null), z);
                return;
            }
            return;
        }
        nn6 nn6Var = (nn6) view;
        nn6Var.setTag(Integer.valueOf(i));
        int i4 = gh5Var.d2;
        if (i >= i4 && i < gh5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = gh5Var.g2;
            if (i >= i5 && i < gh5Var.h2) {
                tLObject = (TLObject) gh5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < gh5Var.d2 || i >= (i2 = gh5Var.e2)) {
            i2 = gh5Var.h2;
        }
        if (tLObject instanceof jub) {
            j = ((jub) tLObject).user_id;
        } else if (tLObject instanceof s8d) {
            j = ((s8d) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = z77.G1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((ksb) tLObject).user_id;
        }
        s8d b2 = gg7.w1(gh5Var.a).b2(Long.valueOf(j));
        if (b2 != null) {
            nn6Var.setCustomImageVisible(gh5Var.Y1.contains(Long.valueOf(b2.id)));
            if (i != i2 - 1) {
                z = true;
            }
            nn6Var.c(b2, null, null, z);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        nn6 nn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            nn6Var = new View(context);
                        } else {
                            ?? zm4Var = new zm4(context, null);
                            zm4Var.setViewType(6);
                            zm4Var.setIsSingleCell(true);
                            zm4Var.e(ave.Og, ave.Ah, ave.Sg);
                            nn6Var = zm4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                        nn6Var = view;
                    }
                } else {
                    ?? qa5Var = new qa5(context, null);
                    bwe.h(ave.Sg, null, qa5Var);
                    qa5Var.setTextColor(ave.zh);
                    nn6Var = qa5Var;
                }
            } else {
                ?? kn6Var = new kn6(context, null);
                int i2 = ave.Yg;
                kn6Var.a(i2, i2);
                kn6Var.setDividerColor(ave.Pg);
                nn6Var = kn6Var;
            }
        } else {
            nn6 nn6Var2 = new nn6(6, 2, null, this.c, false);
            nn6Var2.setCustomRightImage(2131232207);
            nn6Var2.setNameColor(ave.v0(null, ave.Wg, false));
            int v0 = ave.v0(null, ave.Ug, false);
            int v02 = ave.v0(null, ave.Yg, false);
            nn6Var2.S = true;
            nn6Var2.L = v0;
            nn6Var2.M = v02;
            nn6Var2.setDividerColor(ave.Pg);
            nn6Var = nn6Var2;
        }
        return new rc9(nn6Var);
    }
}
