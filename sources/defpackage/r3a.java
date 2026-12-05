package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class r3a implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public r3a(fla flaVar, TLObject tLObject, Context context) {
        this.a = (byte) 17;
        this.b = flaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b;
        String[] strArr;
        String str;
        String a0;
        TLRPC.Chat M0;
        long j = 0;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((z3a) this.b).S();
                c41.b0((rl3) this.c).c(ag6.M0(2131754481, null)).j();
                return;
            case 1:
                p4a p4aVar = (p4a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                p4aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                p4aVar.getSendMessagesHelper().c0(message2.id);
                p4aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 2:
                ((SecretMediaViewer) this.b).L = false;
                ((pj8) this.c).a.v0(false, true);
                return;
            case 3:
                ((SecretMediaViewer) ((cq4) this.b).c).i((File) this.c);
                return;
            case 4:
                ((l5a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 5:
                g8a g8aVar = (g8a) this.b;
                g8aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, g8aVar.M0));
                v7a v7aVar = g8aVar.V1;
                if (v7aVar != null) {
                    v7aVar.run();
                    return;
                }
                return;
            case 6:
                k8a k8aVar = (k8a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = k8aVar.T1;
                k8aVar.l2 = false;
                k8aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kh7.s1(k8aVar.a).k4(messages_messages.users, false);
                    kh7.s1(k8aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message3 = arrayList2.get(i);
                        i++;
                        arrayList.add(new e97(k8aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList.size() < messages_messages.count) {
                        z = true;
                    }
                    k8aVar.j2 = z;
                    k8aVar.i2 = messages_messages.next_rate;
                } else {
                    k8aVar.j2 = false;
                    k8aVar.i2 = 0;
                }
                k8aVar.f2.O(true);
                return;
            case 7:
                k8a k8aVar2 = (k8a) this.b;
                k8aVar2.A2 = false;
                k8aVar2.S1.addAll((ArrayList) this.c);
                k8aVar2.f2.O(true);
                return;
            case 8:
                eaa eaaVar = (eaa) this.b;
                eaaVar.f = null;
                raa raaVar = eaaVar.h;
                raaVar.R = false;
                raaVar.P.c = ((String) this.c).toLowerCase();
                raaVar.e();
                return;
            case 9:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((kea) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 10:
                kea keaVar = (kea) this.b;
                e97 e97Var = (e97) this.c;
                if (e97Var != null && (message = e97Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        keaVar.getNotificationCenter().k(52, Long.valueOf(e97.B0(e97Var.k)), tg4.u(e97Var));
                        return;
                    }
                    return;
                }
                return;
            case 11:
                bea beaVar = ((zda) this.b).b;
                HashSet hashSet = beaVar.c;
                hashSet.remove((String) this.c);
                kea keaVar2 = beaVar.q;
                keaVar2.getNotificationCenter().k(113, Long.valueOf(beaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = beaVar.g;
                    tL_messages_startHistoryImport.import_id = beaVar.k;
                    keaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aea(beaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 12:
                fea feaVar = (fea) this.b;
                HashMap hashMap = feaVar.a;
                hashMap.remove((String) this.c);
                feaVar.o.getNotificationCenter().k(114, feaVar.e);
                if (hashMap.isEmpty()) {
                    feaVar.b();
                    return;
                }
                return;
            case 13:
                uea ueaVar = (uea) this.b;
                bw1 bw1Var = (bw1) this.c;
                if (bw1Var != null) {
                    bw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ueaVar.dismiss();
                    return;
                }
                return;
            case 14:
                ((WindowManager) this.c).removeView(((uea) this.b).C);
                return;
            case 15:
                pl.g((String) this.c);
                c41.b0((nia) this.b).k(false).j();
                return;
            case 16:
                ((nia) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 17:
                fla flaVar = (fla) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    flaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    flaVar.Q0();
                    if (flaVar.d2) {
                        flaVar.A0();
                    }
                }
                flaVar.c2 = false;
                return;
            case 18:
                xoa xoaVar = (xoa) this.b;
                yx8 yx8Var = (yx8) this.c;
                xoaVar.G = null;
                xoaVar.H = null;
                yx8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new x49(yx8Var, (byte) 18)).start();
                return;
            case 19:
                f4b f4bVar = (f4b) this.b;
                f4bVar.e = !f4bVar.e;
                ((Runnable[]) this.c)[0].run();
                f4bVar.k(true);
                return;
            case 20:
                gdb gdbVar = (gdb) this.c;
                dna dnaVar = ((bqa) this.b).c0;
                if (dnaVar != null) {
                    int i2 = gdbVar.a;
                    dnaVar.b.e(i2, dnaVar.d.i(i2));
                    return;
                }
                return;
            case 21:
                c41.b0(((ooa) this.b).f.y1).Q(2131623990, 36, ag6.a0(null, null, 2131742335, ((TLRPC.Chat) this.c).title)).k(true);
                return;
            case 22:
                yoa yoaVar = (yoa) this.b;
                String str2 = (String) this.c;
                if (!yoaVar.w.w1[yoaVar.r].a.isEmpty() && ((b = yoaVar.r) == 1 || b == 4)) {
                    e97 e97Var2 = (e97) a10.g(1, yoaVar.w.w1[b].a);
                    int f1 = e97Var2.f1();
                    long B0 = e97.B0(e97Var2.k);
                    bqa bqaVar = yoaVar.w;
                    if (bqaVar.m1 == bqaVar.y1.getUserConfig().e()) {
                        j = e97Var2.Q1();
                    }
                    yoaVar.F(f1, B0, j, str2);
                } else if (yoaVar.r == 3) {
                    bqa bqaVar2 = yoaVar.w;
                    yoaVar.F(0, bqaVar2.m1, bqaVar2.G, str2);
                }
                byte b2 = yoaVar.r;
                if (b2 == 1 || b2 == 4) {
                    ArrayList arrayList3 = new ArrayList(yoaVar.w.w1[yoaVar.r].a);
                    yoaVar.s++;
                    Utilities.g.b(new ts9(yoaVar, str2, arrayList3, (byte) 25));
                    return;
                }
                return;
            case 23:
                yoa yoaVar2 = (yoa) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                bqa bqaVar3 = yoaVar2.w;
                boolean z2 = bqaVar3.Y0;
                xoa[] xoaVarArr = bqaVar3.n0;
                if (z2) {
                    yoaVar2.s--;
                    int b3 = yoaVar2.b();
                    yoaVar2.d = arrayList4;
                    int b4 = yoaVar2.b();
                    if (yoaVar2.s == 0 || b4 != 0) {
                        bqaVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < xoaVarArr.length; i3++) {
                        xoa xoaVar2 = xoaVarArr[i3];
                        if (xoaVar2.F == yoaVar2.r) {
                            if (yoaVar2.s == 0 && b4 == 0) {
                                xoaVar2.w.d.setText(ag6.M0(2131747845, "NoResult"));
                                xoaVarArr[i3].w.f.setVisibility(8);
                                xoaVarArr[i3].w.e(false, true);
                            } else if (b3 == 0) {
                                bqaVar3.j(xoaVar2.h, 0, null);
                            }
                        }
                    }
                    yoaVar2.f();
                    return;
                }
                return;
            case 24:
                esa esaVar = (esa) this.b;
                esaVar.b = ((TL_account.updateSimBindState) this.c).state;
                esaVar.c = (int) (System.currentTimeMillis() / 1000);
                return;
            case 25:
                awa awaVar = (awa) this.b;
                DictationAsr.p0(awaVar.a, (String) this.c);
                awaVar.e();
                return;
            case 26:
                bwa bwaVar = (bwa) this.b;
                awa awaVar2 = (awa) this.c;
                View view = awaVar2.k0;
                View view2 = bwaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    rz4 rz4Var = new rz4(bwaVar.getParentActivity(), view, bwaVar.getResourceProvider(), new eqa(bwaVar, (byte) 3));
                    rz4Var.M = pl.M(220.0f);
                    rz4Var.n = pl.M(292.0f);
                    rz4Var.L = 0;
                    rz4Var.b0 = true;
                    int v0 = lvb.v0(lvb.G6, bwaVar.getResourceProvider());
                    String v02 = DictationAsr.v0(awaVar2.h, awaVar2.a);
                    for (String str3 : awaVar2.j0) {
                        rz4Var.a(new l7(bwaVar.getParentActivity(), dp3.R(str3), null, v0, str3.equals(v02)), 44, new r3a(awaVar2, str3, (byte) 25));
                    }
                    rz4Var.setFocusableInTouchMode(true);
                    rz4Var.setOnKeyListener(new dz1(rz4Var, (byte) 4));
                    viewGroup.addView(rz4Var, new FrameLayout.LayoutParams(-1, -1));
                    rz4Var.requestFocus();
                    rz4Var.g();
                    return;
                }
                return;
            case 27:
                e eVar = (e) this.b;
                new xxa(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                return;
            case 28:
                pw5 pw5Var = (pw5) this.c;
                Runnable runnable = ((Runnable[]) this.b)[0];
                if (runnable != null) {
                    runnable.run();
                }
                pw5Var.a(0L);
                return;
            default:
                d2b d2bVar = (d2b) this.b;
                Long l = (Long) this.c;
                if (l.longValue() < 0 && (M0 = kh7.s1(d2bVar.a).M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                c41 j2 = d2bVar.j();
                if (TextUtils.isEmpty(str)) {
                    a0 = ag6.M0(2131749397, null);
                } else {
                    a0 = ag6.a0(null, null, 2131749398, str);
                }
                u31 Q = j2.Q(2131623990, 36, pl.U2(a0));
                Q.u = true;
                Q.j();
                return;
        }
    }

    public r3a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
