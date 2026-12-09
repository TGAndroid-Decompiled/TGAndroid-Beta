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
public final class n96 implements View.OnClickListener {
    public final byte a;
    public final fa6 b;

    public n96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                bm.g(fa6Var.W0());
                fa6Var.dismiss();
                return;
            case 1:
                t96 t96Var = fa6Var.v2;
                if (t96Var.r) {
                    t96Var.h.performClick();
                    return;
                } else {
                    t96Var.w.performClick();
                    return;
                }
            case 2:
                t96 t96Var2 = fa6Var.v2;
                if (t96Var2.r) {
                    t96Var2.h.performClick();
                    return;
                } else {
                    t96Var2.w.performClick();
                    return;
                }
            default:
                fa6 fa6Var2 = this.b;
                int i = fa6Var2.Y1;
                HashSet hashSet = fa6Var2.p2;
                if (fa6Var2.a2) {
                    e eVar = fa6Var2.B2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || fa6Var2.e1()) {
                    hi1 hi1Var = fa6Var2.T1;
                    if (hi1Var.a) {
                        fa6Var2.v2.w.callOnClick();
                        hi1 hi1Var2 = fa6Var2.T1;
                        if (hi1Var2.d && hi1Var2.l) {
                            p96 p96Var = new p96(fa6Var2, (byte) 1);
                            if (hi1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            bm.g3(p96Var, j);
                            return;
                        }
                        return;
                    } else if (hi1Var.d && wo0.k() && !fa6Var2.T1.m) {
                        go0.i(fa6Var2.R1, fa6Var2);
                        return;
                    } else {
                        fa6Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                fa6Var2.Z1.add((TLRPC.Chat) it.next());
                            }
                            fa6Var2.j1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = xi7.s1(fa6Var2.a).X1(Long.valueOf(njc.h(fa6Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fa6Var2.H0, fa6Var2.getContext());
                            String G = kh6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList2.size() == 1) {
                                deVar.U = bm.V2(kh6.a0("ChannelLeaveAlertWithName", null, 2131752354, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                deVar.U = bm.V2(kh6.a0("ChatsLeaveAlert", null, 2131752134, new Object[0]));
                            }
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            alertDialog$Builder.j(kh6.M0(2131742949, null), new lw2(fa6Var2, arrayList2, X1, false, (byte) 15));
                            deVar.show();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, fa6Var2.H0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    fa6Var2.dismiss();
                    return;
                } else {
                    fa6Var2.k1(null);
                    return;
                }
        }
    }
}
