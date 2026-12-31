package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class j76 implements View.OnClickListener {
    public final byte a;
    public final z76 b;

    public j76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                pm.g(z76Var.X0());
                z76Var.dismiss();
                return;
            case 1:
                p76 p76Var = z76Var.y2;
                if (p76Var.w) {
                    p76Var.r.performClick();
                    return;
                } else {
                    p76Var.y.performClick();
                    return;
                }
            case 2:
                p76 p76Var2 = z76Var.y2;
                if (p76Var2.w) {
                    p76Var2.r.performClick();
                    return;
                } else {
                    p76Var2.y.performClick();
                    return;
                }
            default:
                z76 z76Var2 = this.b;
                int i = z76Var2.b2;
                HashSet hashSet = z76Var2.s2;
                if (z76Var2.d2) {
                    e eVar = z76Var2.E2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || z76Var2.f1()) {
                    vh1 vh1Var = z76Var2.W1;
                    if (vh1Var.a) {
                        z76Var2.y2.y.callOnClick();
                        vh1 vh1Var2 = z76Var2.W1;
                        if (vh1Var2.d && vh1Var2.l) {
                            m76 m76Var = new m76(z76Var2, (byte) 1);
                            if (vh1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            pm.i3(m76Var, j);
                            return;
                        }
                        return;
                    } else if (vh1Var.d && fp0.k() && !z76Var2.W1.m) {
                        x3h.i(z76Var2.U1, z76Var2);
                        return;
                    } else {
                        z76Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                z76Var2.c2.add((iqb) it.next());
                            }
                            z76Var2.k1(arrayList);
                            return;
                        } else if (i == 5) {
                            s8d b2 = gg7.w1(z76Var2.a).b2(Long.valueOf(zhf.h(z76Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((iqb) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z76Var2.K0, z76Var2.getContext());
                            String G = rf6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = G;
                            if (arrayList2.size() == 1) {
                                bfVar.X = pm.X2(rf6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((iqb) arrayList2.get(0)).title));
                            } else {
                                bfVar.X = pm.X2(rf6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                            }
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.j(rf6.M0(2131742772, null), new qu2(z76Var2, arrayList2, b2, false, (byte) 15));
                            bfVar.show();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, z76Var2.K0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    z76Var2.dismiss();
                    return;
                } else {
                    z76Var2.l1(null);
                    return;
                }
        }
    }
}
