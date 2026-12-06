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
public final class g86 implements View.OnClickListener {
    public final byte a;
    public final z86 b;

    public g86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                ul.g(z86Var.W0());
                z86Var.dismiss();
                return;
            case 1:
                n86 n86Var = z86Var.v2;
                if (n86Var.r) {
                    n86Var.h.performClick();
                    return;
                } else {
                    n86Var.w.performClick();
                    return;
                }
            case 2:
                n86 n86Var2 = z86Var.v2;
                if (n86Var2.r) {
                    n86Var2.h.performClick();
                    return;
                } else {
                    n86Var2.w.performClick();
                    return;
                }
            default:
                z86 z86Var2 = this.b;
                int i = z86Var2.Y1;
                HashSet hashSet = z86Var2.p2;
                if (z86Var2.a2) {
                    e eVar = z86Var2.B2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || z86Var2.e1()) {
                    di1 di1Var = z86Var2.T1;
                    if (di1Var.a) {
                        z86Var2.v2.w.callOnClick();
                        di1 di1Var2 = z86Var2.T1;
                        if (di1Var2.d && di1Var2.l) {
                            i86 i86Var = new i86(z86Var2, (byte) 1);
                            if (di1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            ul.f3(i86Var, j);
                            return;
                        }
                        return;
                    } else if (di1Var.d && ro0.k() && !z86Var2.T1.m) {
                        bo0.i(z86Var2.R1, z86Var2);
                        return;
                    } else {
                        z86Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                z86Var2.Z1.add((TLRPC.Chat) it.next());
                            }
                            z86Var2.j1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = qh7.s1(z86Var2.a).X1(Long.valueOf(uic.h(z86Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z86Var2.H0, z86Var2.getContext());
                            String G = fg6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = G;
                            if (arrayList2.size() == 1) {
                                wdVar.U = ul.U2(fg6.a0("ChannelLeaveAlertWithName", null, 2131752354, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                wdVar.U = ul.U2(fg6.a0("ChatsLeaveAlert", null, 2131752134, new Object[0]));
                            }
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.j(fg6.M0(2131742958, null), new gw2(z86Var2, arrayList2, X1, false, (byte) 15));
                            wdVar.show();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, z86Var2.H0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    z86Var2.dismiss();
                    return;
                } else {
                    z86Var2.k1(null);
                    return;
                }
        }
    }
}
