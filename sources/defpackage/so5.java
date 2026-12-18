package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class so5 extends an9 {
    public final Context c;
    public final wo5 d;

    public so5(wo5 wo5Var, Context context) {
        this.d = wo5Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        View view = co9Var.a;
        if (!(view instanceof ov6) || !this.d.Y1.contains(Long.valueOf(((ov6) view).getUserId()))) {
            int i = co9Var.f;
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
        wo5 wo5Var = this.d;
        if (i < wo5Var.d2 || i >= wo5Var.e2) {
            if (i < wo5Var.g2 || i >= wo5Var.h2) {
                if (i == wo5Var.b2) {
                    return 1;
                }
                if (i != wo5Var.i2 && i != wo5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == wo5Var.c2) {
                        return 4;
                    }
                    if (i == wo5Var.j2) {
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
    public final void t(co9 co9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        wo5 wo5Var = this.d;
        ArrayList arrayList = wo5Var.Q1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    og5 og5Var = (og5) view;
                    if (i == wo5Var.i2) {
                        og5Var.setText(on6.M0(2131752300, null));
                        return;
                    } else if (i == wo5Var.f2) {
                        if (wo5Var.a2) {
                            og5Var.setText(on6.M0(2131742244, null));
                            return;
                        } else {
                            og5Var.setText(on6.M0(2131749141, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            lv6 lv6Var = (lv6) view;
            if (i == wo5Var.b2) {
                if ((!wo5Var.V1 || wo5Var.W1) && wo5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                lv6Var.b(2131232217, 7, on6.M0(2131742908, null), z);
                return;
            }
            return;
        }
        ov6 ov6Var = (ov6) view;
        ov6Var.setTag(Integer.valueOf(i));
        int i4 = wo5Var.d2;
        if (i >= i4 && i < wo5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = wo5Var.g2;
            if (i >= i5 && i < wo5Var.h2) {
                tLObject = (TLObject) wo5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < wo5Var.d2 || i >= (i2 = wo5Var.e2)) {
            i2 = wo5Var.h2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = ep7.s1(wo5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            ov6Var.setCustomImageVisible(wo5Var.Y1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ov6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ov6Var = new View(context);
                        } else {
                            ?? js4Var = new js4(context, null);
                            js4Var.setViewType(6);
                            js4Var.setIsSingleCell(true);
                            js4Var.e(j6c.Og, j6c.Ah, j6c.Sg);
                            ov6Var = js4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                        ov6Var = view;
                    }
                } else {
                    ?? og5Var = new og5(context, null);
                    m7c.h(j6c.Sg, null, og5Var);
                    og5Var.setTextColor(j6c.zh);
                    ov6Var = og5Var;
                }
            } else {
                ?? lv6Var = new lv6(context, null);
                int i2 = j6c.Yg;
                lv6Var.a(i2, i2);
                lv6Var.setDividerColor(j6c.Pg);
                ov6Var = lv6Var;
            }
        } else {
            ov6 ov6Var2 = new ov6(this.c, 6, 2, false, null);
            ov6Var2.setCustomRightImage(2131232206);
            ov6Var2.setNameColor(j6c.v0(null, j6c.Wg, false));
            int v0 = j6c.v0(null, j6c.Ug, false);
            int v02 = j6c.v0(null, j6c.Yg, false);
            ov6Var2.S = true;
            ov6Var2.L = v0;
            ov6Var2.M = v02;
            ov6Var2.setDividerColor(j6c.Pg);
            ov6Var = ov6Var2;
        }
        return new co9(ov6Var);
    }
}
