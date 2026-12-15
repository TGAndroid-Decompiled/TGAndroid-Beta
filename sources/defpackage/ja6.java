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
public final class ja6 implements View.OnClickListener {
    public final byte a;
    public final bb6 b;

    public ja6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                bm.g(bb6Var.W0());
                bb6Var.dismiss();
                return;
            case 1:
                pa6 pa6Var = bb6Var.v2;
                if (pa6Var.r) {
                    pa6Var.h.performClick();
                    return;
                } else {
                    pa6Var.w.performClick();
                    return;
                }
            case 2:
                pa6 pa6Var2 = bb6Var.v2;
                if (pa6Var2.r) {
                    pa6Var2.h.performClick();
                    return;
                } else {
                    pa6Var2.w.performClick();
                    return;
                }
            default:
                bb6 bb6Var2 = this.b;
                int i = bb6Var2.Y1;
                HashSet hashSet = bb6Var2.p2;
                if (bb6Var2.a2) {
                    e eVar = bb6Var2.B2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || bb6Var2.e1()) {
                    ii1 ii1Var = bb6Var2.T1;
                    if (ii1Var.a) {
                        bb6Var2.v2.w.callOnClick();
                        ii1 ii1Var2 = bb6Var2.T1;
                        if (ii1Var2.d && ii1Var2.l) {
                            la6 la6Var = new la6(bb6Var2, (byte) 1);
                            if (ii1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            bm.g3(la6Var, j);
                            return;
                        }
                        return;
                    } else if (ii1Var.d && xo0.k() && !bb6Var2.T1.m) {
                        ho0.i(bb6Var2.R1, bb6Var2);
                        return;
                    } else {
                        bb6Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                bb6Var2.Z1.add((TLRPC.Chat) it.next());
                            }
                            bb6Var2.j1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = lj7.s1(bb6Var2.a).X1(Long.valueOf(dlc.h(bb6Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bb6Var2.H0, bb6Var2.getContext());
                            String G = hi6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList2.size() == 1) {
                                deVar.U = bm.V2(hi6.a0("ChannelLeaveAlertWithName", null, 2131752355, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                deVar.U = bm.V2(hi6.a0("ChatsLeaveAlert", null, 2131752135, new Object[0]));
                            }
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(hi6.M0(2131742918, null), new ww2(bb6Var2, arrayList2, X1, false, (byte) 15));
                            deVar.show();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, bb6Var2.H0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    bb6Var2.dismiss();
                    return;
                } else {
                    bb6Var2.k1(null);
                    return;
                }
        }
    }
}
