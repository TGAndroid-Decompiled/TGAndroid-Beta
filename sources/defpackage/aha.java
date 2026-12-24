package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getSimBindState;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.StickersActivity;
public final class aha implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public aha(jxa jxaVar, TLObject tLObject, Context context) {
        this.a = (byte) 14;
        this.b = jxaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b;
        String[] strArr;
        long j = 0;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (this.a) {
            case 0:
                ((bha) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 1:
                xja xjaVar = (xja) this.b;
                xjaVar.u(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, xjaVar.P0));
                nja njaVar = xjaVar.Y1;
                if (njaVar != null) {
                    njaVar.run();
                    return;
                }
                return;
            case 2:
                cka ckaVar = (cka) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = ckaVar.W1;
                ckaVar.o2 = false;
                ckaVar.n2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pq7.v1(ckaVar.a).o4(messages_messages.users, false);
                    pq7.v1(ckaVar.a).h4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message2 = arrayList2.get(i);
                        i++;
                        arrayList.add(new fi7(ckaVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList.size() < messages_messages.count) {
                        z = true;
                    }
                    ckaVar.m2 = z;
                    ckaVar.l2 = messages_messages.next_rate;
                } else {
                    ckaVar.m2 = false;
                    ckaVar.l2 = 0;
                }
                ckaVar.i2.O(true);
                return;
            case 3:
                cka ckaVar2 = (cka) this.b;
                ckaVar2.D2 = false;
                ckaVar2.V1.addAll((ArrayList) this.c);
                ckaVar2.i2.O(true);
                return;
            case 4:
                zla zlaVar = (zla) this.b;
                zlaVar.f = null;
                mma mmaVar = zlaVar.h;
                mmaVar.U = false;
                mmaVar.S.c = ((String) this.c).toLowerCase();
                mmaVar.e();
                return;
            case 5:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((eqa) this.b).getMessagesController().b4(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 6:
                eqa eqaVar = (eqa) this.b;
                fi7 fi7Var = (fi7) this.c;
                if (fi7Var != null && (message = fi7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        eqaVar.getNotificationCenter().k(52, Long.valueOf(fi7.E0(fi7Var.k)), yz6.r(fi7Var));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                vpa vpaVar = ((tpa) this.b).b;
                HashSet hashSet = vpaVar.c;
                hashSet.remove((String) this.c);
                eqa eqaVar2 = vpaVar.q;
                eqaVar2.getNotificationCenter().k(113, Long.valueOf(vpaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = vpaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = vpaVar.k;
                    eqaVar2.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new upa(vpaVar, tLMethod_messages_startHistoryImport));
                    return;
                }
                return;
            case 8:
                zpa zpaVar = (zpa) this.b;
                HashMap hashMap = zpaVar.a;
                hashMap.remove((String) this.c);
                zpaVar.o.getNotificationCenter().k(114, zpaVar.e);
                if (hashMap.isEmpty()) {
                    zpaVar.b();
                    return;
                }
                return;
            case 9:
                oqa oqaVar = (oqa) this.b;
                yx1 yx1Var = (yx1) this.c;
                if (yx1Var != null) {
                    yx1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    oqaVar.dismiss();
                    return;
                }
                return;
            case 10:
                ((WindowManager) this.c).removeView(((oqa) this.b).C);
                return;
            case 11:
                ((wqa) this.b).i((Bitmap) this.c);
                return;
            case 12:
                cn.g((String) this.c);
                d61.b0((rua) this.b).k(false).j();
                return;
            case 13:
                ((rua) this.b).n0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 14:
                jxa jxaVar = (jxa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    jxaVar.e2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    jxaVar.R0();
                    if (jxaVar.g2) {
                        jxaVar.B0();
                    }
                }
                jxaVar.f2 = false;
                return;
            case 15:
                w0b w0bVar = (w0b) this.b;
                p89 p89Var = (p89) this.c;
                w0bVar.H = null;
                w0bVar.I = null;
                p89Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new j59(p89Var, (byte) 23)).start();
                return;
            case 16:
                pgb pgbVar = (pgb) this.b;
                pgbVar.e = !pgbVar.e;
                ((Runnable[]) this.c)[0].run();
                pgbVar.k(true);
                return;
            case 17:
                npb npbVar = (npb) this.c;
                gza gzaVar = ((a2b) this.b).P;
                if (gzaVar != null) {
                    int i2 = npbVar.a;
                    gzaVar.b.f(i2, gzaVar.d.i(i2));
                    return;
                }
                return;
            case 18:
                d61.b0(((n0b) this.b).f.k1).Q(2131623990, 36, xo6.a0(null, null, 2131742179, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 19:
                x0b x0bVar = (x0b) this.b;
                String str = (String) this.c;
                if (!x0bVar.w.i1[x0bVar.r].a.isEmpty() && ((b = x0bVar.r) == 1 || b == 4)) {
                    fi7 fi7Var2 = (fi7) y50.g(1, x0bVar.w.i1[b].a);
                    int i1 = fi7Var2.i1();
                    long E0 = fi7.E0(fi7Var2.k);
                    a2b a2bVar = x0bVar.w;
                    if (a2bVar.c1 == a2bVar.k1.getUserConfig().e()) {
                        j = fi7Var2.W1();
                    }
                    x0bVar.F(i1, E0, j, str);
                } else if (x0bVar.r == 3) {
                    a2b a2bVar2 = x0bVar.w;
                    x0bVar.F(0, a2bVar2.c1, a2bVar2.d, str);
                }
                byte b2 = x0bVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList3 = new ArrayList(x0bVar.w.i1[x0bVar.r].a);
                    x0bVar.s++;
                    Utilities.g.b(new sta(x0bVar, str, arrayList3, (byte) 6));
                    return;
                }
                return;
            case 20:
                x0b x0bVar2 = (x0b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                a2b a2bVar3 = x0bVar2.w;
                boolean z3 = a2bVar3.M0;
                w0b[] w0bVarArr = a2bVar3.b0;
                if (z3) {
                    x0bVar2.s--;
                    int b3 = x0bVar2.b();
                    x0bVar2.d = arrayList4;
                    int b4 = x0bVar2.b();
                    if (x0bVar2.s == 0 || b4 != 0) {
                        a2bVar3.D1(false);
                    }
                    for (int i3 = 0; i3 < w0bVarArr.length; i3++) {
                        w0b w0bVar2 = w0bVarArr[i3];
                        if (w0bVar2.y == x0bVar2.r) {
                            if (x0bVar2.s == 0 && b4 == 0) {
                                w0bVar2.r.d.setText(xo6.M0(2131747733, "NoResult"));
                                w0bVarArr[i3].r.f.setVisibility(8);
                                w0bVarArr[i3].r.e(false, true);
                            } else if (b3 == 0) {
                                a2bVar3.j(w0bVar2.h, 0, null);
                            }
                        }
                    }
                    x0bVar2.f();
                    return;
                }
                return;
            case 21:
                k4b k4bVar = (k4b) this.b;
                kyc kycVar = (kyc) this.c;
                if (!k4bVar.r()) {
                    cn.g3(new iq0(kycVar, (byte) 13));
                    return;
                }
                k4bVar.V = true;
                long d = k4bVar.d("recovery", true);
                if (d == 0) {
                    k4bVar.l(2, kycVar);
                    return;
                }
                k4bVar.K = d;
                k4bVar.L = new i4b(k4bVar, kycVar, d, false);
                return;
            case 22:
                ((k4b) this.b).c(((TL_account.updateSimBindState) this.c).state, "update");
                return;
            case 23:
                ((vh9) this.b).a((String) this.c);
                return;
            case 24:
                ((ww1) this.b).a((Boolean) this.c);
                return;
            case 25:
                k4b k4bVar2 = (k4b) this.b;
                g4b g4bVar = (g4b) this.c;
                if (g4bVar != null) {
                    z2 = true;
                }
                if (!k4bVar2.H || z2) {
                    k4bVar2.H = true;
                    k4bVar2.getConnectionsManager().sendRequest(new TLMethod_account_getSimBindState(), new cm1(k4bVar2, z2, g4bVar, (byte) 15), 2);
                    return;
                }
                return;
            case 26:
                ((r5b) ((pl2) this.b).c).d.c((v0d) this.c);
                return;
            case 27:
                f8b f8bVar = (f8b) this.b;
                DictationAsr.F0(f8bVar.a, (String) this.c);
                f8bVar.f();
                return;
            case 28:
                g8b g8bVar = (g8b) this.b;
                f8b f8bVar2 = (f8b) this.c;
                View view = f8bVar2.y0;
                View view2 = g8bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    z65 z65Var = new z65(g8bVar.getParentActivity(), view, g8bVar.getResourceProvider(), new wka(g8bVar, (byte) 10));
                    z65Var.P = cn.M(220.0f);
                    z65Var.n = cn.M(292.0f);
                    z65Var.O = 0;
                    z65Var.e0 = true;
                    int u0 = l8c.u0(l8c.A6, g8bVar.getResourceProvider());
                    String M0 = DictationAsr.M0(f8bVar2.L, f8bVar2.a);
                    for (String str2 : f8bVar2.x0) {
                        z65Var.a(new m7(g8bVar.getParentActivity(), ut3.R(str2), null, u0, str2.equals(M0)), 44, new aha(f8bVar2, str2, (byte) 27));
                    }
                    z65Var.setFocusableInTouchMode(true);
                    z65Var.setOnKeyListener(new e12(z65Var, (byte) 4));
                    viewGroup.addView(z65Var, new FrameLayout.LayoutParams(-1, -1));
                    z65Var.requestFocus();
                    z65Var.g();
                    return;
                }
                return;
            default:
                e eVar = (e) this.b;
                new bab(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                return;
        }
    }

    public aha(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
