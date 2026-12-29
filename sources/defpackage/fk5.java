package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fk5 extends bh9 {
    public final Context c;
    public final ik5 d;

    public fk5(ik5 ik5Var, Context context) {
        this.d = ik5Var;
        this.c = context;
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        View view = ci9Var.a;
        if (!(view instanceof fr6) || !this.d.Y1.contains(Long.valueOf(((fr6) view).getUserId()))) {
            int i = ci9Var.f;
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
        ik5 ik5Var = this.d;
        if (i < ik5Var.d2 || i >= ik5Var.e2) {
            if (i < ik5Var.g2 || i >= ik5Var.h2) {
                if (i == ik5Var.b2) {
                    return 1;
                }
                if (i != ik5Var.i2 && i != ik5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == ik5Var.c2) {
                        return 4;
                    }
                    if (i == ik5Var.j2) {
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
    public final void t(ci9 ci9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        ik5 ik5Var = this.d;
        ArrayList arrayList = ik5Var.Q1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    kd5 kd5Var = (kd5) view;
                    if (i == ik5Var.i2) {
                        kd5Var.setText(fj6.M0(2131752265, null));
                        return;
                    } else if (i == ik5Var.f2) {
                        if (ik5Var.a2) {
                            kd5Var.setText(fj6.M0(2131742136, null));
                            return;
                        } else {
                            kd5Var.setText(fj6.M0(2131749098, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            br6 br6Var = (br6) view;
            if (i == ik5Var.b2) {
                if ((!ik5Var.V1 || ik5Var.W1) && ik5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                br6Var.b(2131232218, 7, fj6.M0(2131742800, null), z);
                return;
            }
            return;
        }
        fr6 fr6Var = (fr6) view;
        fr6Var.setTag(Integer.valueOf(i));
        int i4 = ik5Var.d2;
        if (i >= i4 && i < ik5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = ik5Var.g2;
            if (i >= i5 && i < ik5Var.h2) {
                tLObject = (TLObject) ik5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < ik5Var.d2 || i >= (i2 = ik5Var.e2)) {
            i2 = ik5Var.h2;
        }
        if (tLObject instanceof zzb) {
            j = ((zzb) tLObject).user_id;
        } else if (tLObject instanceof k2d) {
            j = ((k2d) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        k2d b2 = mk7.w1(ik5Var.a).b2(Long.valueOf(j));
        if (b2 != null) {
            fr6Var.setCustomImageVisible(ik5Var.Y1.contains(Long.valueOf(b2.id)));
            if (i != i2 - 1) {
                z = true;
            }
            fr6Var.c(b2, null, null, z);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        fr6 fr6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            fr6Var = new View(context);
                        } else {
                            ?? lp4Var = new lp4(context, null);
                            lp4Var.setViewType(6);
                            lp4Var.setIsSingleCell(true);
                            lp4Var.e(yle.Og, yle.Ah, yle.Sg);
                            fr6Var = lp4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                        fr6Var = view;
                    }
                } else {
                    ?? kd5Var = new kd5(context, null);
                    ane.h(yle.Sg, null, kd5Var);
                    kd5Var.setTextColor(yle.zh);
                    fr6Var = kd5Var;
                }
            } else {
                ?? br6Var = new br6(context, null);
                int i2 = yle.Yg;
                br6Var.a(i2, i2);
                br6Var.setDividerColor(yle.Pg);
                fr6Var = br6Var;
            }
        } else {
            fr6 fr6Var2 = new fr6(6, 2, null, this.c, false);
            fr6Var2.setCustomRightImage(2131232207);
            fr6Var2.setNameColor(yle.v0(null, yle.Wg, false));
            int v0 = yle.v0(null, yle.Ug, false);
            int v02 = yle.v0(null, yle.Yg, false);
            fr6Var2.S = true;
            fr6Var2.L = v0;
            fr6Var2.M = v02;
            fr6Var2.setDividerColor(yle.Pg);
            fr6Var = fr6Var2;
        }
        return new ci9(fr6Var);
    }
}
