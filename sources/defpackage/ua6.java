package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ua6 implements View.OnClickListener {
    public final byte a;
    public final kb6 b;

    public ua6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                nm.g(kb6Var.X0());
                kb6Var.dismiss();
                return;
            case 1:
                ab6 ab6Var = kb6Var.y2;
                if (ab6Var.w) {
                    ab6Var.r.performClick();
                    return;
                } else {
                    ab6Var.y.performClick();
                    return;
                }
            case 2:
                ab6 ab6Var2 = kb6Var.y2;
                if (ab6Var2.w) {
                    ab6Var2.r.performClick();
                    return;
                } else {
                    ab6Var2.y.performClick();
                    return;
                }
            default:
                kb6 kb6Var2 = this.b;
                int i = kb6Var2.b2;
                HashSet hashSet = kb6Var2.s2;
                if (kb6Var2.d2) {
                    e eVar = kb6Var2.E2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || kb6Var2.f1()) {
                    ki1 ki1Var = kb6Var2.W1;
                    if (ki1Var.a) {
                        kb6Var2.y2.y.callOnClick();
                        ki1 ki1Var2 = kb6Var2.W1;
                        if (ki1Var2.d && ki1Var2.l) {
                            wa6 wa6Var = new wa6(kb6Var2, (byte) 1);
                            if (ki1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            nm.i3(wa6Var, j);
                            return;
                        }
                        return;
                    } else if (ki1Var.d && mp0.k() && !kb6Var2.W1.m) {
                        xo0.i(kb6Var2.U1, kb6Var2);
                        return;
                    } else {
                        kb6Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                kb6Var2.c2.add((bxb) it.next());
                            }
                            kb6Var2.k1(arrayList);
                            return;
                        } else if (i == 5) {
                            k2d b2 = mk7.w1(kb6Var2.a).b2(Long.valueOf(t9f.h(kb6Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((bxb) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb6Var2.K0, kb6Var2.getContext());
                            String G = fj6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            if (arrayList2.size() == 1) {
                                zeVar.X = nm.X2(fj6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((bxb) arrayList2.get(0)).title));
                            } else {
                                zeVar.X = nm.X2(fj6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                            }
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.j(fj6.M0(2131742774, null), new fw2(kb6Var2, arrayList2, b2, false, (byte) 15));
                            zeVar.show();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, kb6Var2.K0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    kb6Var2.dismiss();
                    return;
                } else {
                    kb6Var2.l1(null);
                    return;
                }
        }
    }
}
