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
public final class b86 implements View.OnClickListener {
    public final byte a;
    public final u86 b;

    public b86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                pl.g(u86Var.W0());
                u86Var.dismiss();
                return;
            case 1:
                i86 i86Var = u86Var.v2;
                if (i86Var.r) {
                    i86Var.h.performClick();
                    return;
                } else {
                    i86Var.w.performClick();
                    return;
                }
            case 2:
                i86 i86Var2 = u86Var.v2;
                if (i86Var2.r) {
                    i86Var2.h.performClick();
                    return;
                } else {
                    i86Var2.w.performClick();
                    return;
                }
            default:
                u86 u86Var2 = this.b;
                int i = u86Var2.Y1;
                HashSet hashSet = u86Var2.p2;
                if (u86Var2.a2) {
                    e eVar = u86Var2.B2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || u86Var2.e1()) {
                    xh1 xh1Var = u86Var2.T1;
                    if (xh1Var.a) {
                        u86Var2.v2.w.callOnClick();
                        xh1 xh1Var2 = u86Var2.T1;
                        if (xh1Var2.d && xh1Var2.l) {
                            d86 d86Var = new d86(u86Var2, (byte) 1);
                            if (xh1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            pl.f3(d86Var, j);
                            return;
                        }
                        return;
                    } else if (xh1Var.d && mo0.k() && !u86Var2.T1.m) {
                        wn0.i(u86Var2.R1, u86Var2);
                        return;
                    } else {
                        u86Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                u86Var2.Z1.add((TLRPC.Chat) it.next());
                            }
                            u86Var2.j1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = kh7.s1(u86Var2.a).X1(Long.valueOf(nic.h(u86Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u86Var2.H0, u86Var2.getContext());
                            String G = ag6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = G;
                            if (arrayList2.size() == 1) {
                                qdVar.U = pl.U2(ag6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                qdVar.U = pl.U2(ag6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                            }
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.j(ag6.M0(2131742957, null), new bw2(u86Var2, arrayList2, X1, false, (byte) 15));
                            qdVar.show();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, u86Var2.H0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    u86Var2.dismiss();
                    return;
                } else {
                    u86Var2.k1(null);
                    return;
                }
        }
    }
}
