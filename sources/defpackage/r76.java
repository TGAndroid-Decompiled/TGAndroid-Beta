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
public final class r76 implements View.OnClickListener {
    public final byte a;
    public final j86 b;

    public r76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                ol.g(j86Var.W0());
                j86Var.dismiss();
                return;
            case 1:
                x76 x76Var = j86Var.v2;
                if (x76Var.r) {
                    x76Var.h.performClick();
                    return;
                } else {
                    x76Var.w.performClick();
                    return;
                }
            case 2:
                x76 x76Var2 = j86Var.v2;
                if (x76Var2.r) {
                    x76Var2.h.performClick();
                    return;
                } else {
                    x76Var2.w.performClick();
                    return;
                }
            default:
                j86 j86Var2 = this.b;
                int i = j86Var2.Y1;
                HashSet hashSet = j86Var2.p2;
                if (j86Var2.a2) {
                    e eVar = j86Var2.B2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || j86Var2.e1()) {
                    xh1 xh1Var = j86Var2.T1;
                    if (xh1Var.a) {
                        j86Var2.v2.w.callOnClick();
                        xh1 xh1Var2 = j86Var2.T1;
                        if (xh1Var2.d && xh1Var2.l) {
                            t76 t76Var = new t76(j86Var2, (byte) 1);
                            if (xh1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            ol.e3(t76Var, j);
                            return;
                        }
                        return;
                    } else if (xh1Var.d && lo0.k() && !j86Var2.T1.m) {
                        vn0.i(j86Var2.R1, j86Var2);
                        return;
                    } else {
                        j86Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                j86Var2.Z1.add((TLRPC.Chat) it.next());
                            }
                            j86Var2.j1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = zg7.s1(j86Var2.a).X1(Long.valueOf(ygc.h(j86Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j86Var2.H0, j86Var2.getContext());
                            String G = pf6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = G;
                            if (arrayList2.size() == 1) {
                                pdVar.U = ol.T2(pf6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                pdVar.U = ol.T2(pf6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                            }
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.j(pf6.M0(2131743002, null), new bw2(j86Var2, arrayList2, X1, false, (byte) 15));
                            pdVar.show();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, j86Var2.H0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    j86Var2.dismiss();
                    return;
                } else {
                    j86Var2.k1(null);
                    return;
                }
        }
    }
}
