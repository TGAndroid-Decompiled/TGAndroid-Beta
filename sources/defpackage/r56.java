package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class r56 implements View.OnClickListener {
    public final byte a;
    public final j66 b;

    public r56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                hm.g(j66Var.c1());
                j66Var.dismiss();
                return;
            case 1:
                y56 y56Var = j66Var.z2;
                if (y56Var.r) {
                    y56Var.h.performClick();
                    return;
                } else {
                    y56Var.w.performClick();
                    return;
                }
            case 2:
                y56 y56Var2 = j66Var.z2;
                if (y56Var2.r) {
                    y56Var2.h.performClick();
                    return;
                } else {
                    y56Var2.w.performClick();
                    return;
                }
            default:
                j66 j66Var2 = this.b;
                int i = j66Var2.c2;
                HashSet hashSet = j66Var2.t2;
                if (j66Var2.e2) {
                    e eVar = j66Var2.F2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || j66Var2.k1()) {
                    wh1 wh1Var = j66Var2.X1;
                    if (wh1Var.a) {
                        j66Var2.z2.w.callOnClick();
                        wh1 wh1Var2 = j66Var2.X1;
                        if (wh1Var2.d && wh1Var2.l) {
                            t56 t56Var = new t56(j66Var2, (byte) 1);
                            if (wh1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            hm.d3(t56Var, j);
                            return;
                        }
                        return;
                    } else if (wh1Var.d && oo0.k() && !j66Var2.X1.m) {
                        yn0.i(j66Var2.V1, j66Var2);
                        return;
                    } else {
                        j66Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                j66Var2.d2.add((TLRPC.Chat) it.next());
                            }
                            j66Var2.p1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User Y1 = ye7.t1(j66Var2.a).Y1(Long.valueOf(aec.h(j66Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j66Var2.J0, j66Var2.getContext());
                            String G = nd6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = G;
                            if (arrayList2.size() == 1) {
                                ieVar.U = hm.S2(nd6.a0("ChannelLeaveAlertWithName", null, 2131752329, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                ieVar.U = hm.S2(nd6.a0("ChatsLeaveAlert", null, 2131752109, new Object[0]));
                            }
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.j(nd6.M0(2131742984, null), new kv2(j66Var2, arrayList2, Y1, false, (byte) 15));
                            ieVar.show();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, j66Var2.J0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    j66Var2.dismiss();
                    return;
                } else {
                    j66Var2.q1(null);
                    return;
                }
        }
    }
}
