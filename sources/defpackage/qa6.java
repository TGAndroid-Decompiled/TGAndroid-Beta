package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class qa6 implements View.OnClickListener {
    public final byte a;
    public final gb6 b;

    public qa6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                nm.g(gb6Var.X0());
                gb6Var.dismiss();
                return;
            case 1:
                wa6 wa6Var = gb6Var.y2;
                if (wa6Var.w) {
                    wa6Var.r.performClick();
                    return;
                } else {
                    wa6Var.y.performClick();
                    return;
                }
            case 2:
                wa6 wa6Var2 = gb6Var.y2;
                if (wa6Var2.w) {
                    wa6Var2.r.performClick();
                    return;
                } else {
                    wa6Var2.y.performClick();
                    return;
                }
            default:
                gb6 gb6Var2 = this.b;
                int i = gb6Var2.b2;
                HashSet hashSet = gb6Var2.s2;
                if (gb6Var2.d2) {
                    e eVar = gb6Var2.E2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || gb6Var2.f1()) {
                    ji1 ji1Var = gb6Var2.W1;
                    if (ji1Var.a) {
                        gb6Var2.y2.y.callOnClick();
                        ji1 ji1Var2 = gb6Var2.W1;
                        if (ji1Var2.d && ji1Var2.l) {
                            sa6 sa6Var = new sa6(gb6Var2, (byte) 1);
                            if (ji1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            nm.i3(sa6Var, j);
                            return;
                        }
                        return;
                    } else if (ji1Var.d && mp0.k() && !gb6Var2.W1.m) {
                        xo0.i(gb6Var2.U1, gb6Var2);
                        return;
                    } else {
                        gb6Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                gb6Var2.c2.add((tub) it.next());
                            }
                            gb6Var2.k1(arrayList);
                            return;
                        } else if (i == 5) {
                            qzc b2 = gj7.w1(gb6Var2.a).b2(Long.valueOf(b6f.h(gb6Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((tub) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gb6Var2.K0, gb6Var2.getContext());
                            String G = ki6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            if (arrayList2.size() == 1) {
                                zeVar.X = nm.X2(ki6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((tub) arrayList2.get(0)).title));
                            } else {
                                zeVar.X = nm.X2(ki6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                            }
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.j(ki6.M0(2131742809, null), new ew2(gb6Var2, arrayList2, b2, false, (byte) 15));
                            zeVar.show();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, gb6Var2.K0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    gb6Var2.dismiss();
                    return;
                } else {
                    gb6Var2.l1(null);
                    return;
                }
        }
    }
}
